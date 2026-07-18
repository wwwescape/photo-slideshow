package com.wwwescape.photoslideshow.data.googlephotos

/**
 * Google Photos access uses Google Play services' [com.google.android.gms.auth.api.identity.AuthorizationClient]
 * ("Authorize access to Google user data" — https://developer.android.com/identity/authorization),
 * not the OAuth device-authorization ("TVs and Limited Input Devices") grant: that grant type only
 * supports a small fixed allow-list of scopes (openid/email/profile, limited Drive, YouTube) and
 * Google's servers reject anything else — including the Photos Picker scope — with `invalid_scope`.
 *
 * AuthorizationClient resolves the caller's own registered OAuth client automatically from the
 * app's package name + signing certificate, so there's no client ID/secret to embed in code here.
 * That lookup is keyed on the exact package name below plus the signing cert, resolved against
 * whatever Android OAuth clients exist in Google Cloud. Two Android OAuth clients are registered
 * under `com.wwwescape.photoslideshow` in the "Photo Slideshow" Cloud project — one for the debug
 * keystore fingerprint, one for the release/upload keystore fingerprint (an Android client holds a
 * single SHA-1). Editing or adding a client (APIs & Services → Credentials) is only needed again if
 * the package name or a signing keystore changes; get a keystore's fingerprint with
 * `keytool -list -v -keystore <path>`. No client secret is issued for this client type — it isn't
 * needed on-device.
 *
 * The app's OAuth consent screen (Google Auth Platform) test-user list from the earlier device-flow
 * setup still applies here unchanged.
 */
internal object GooglePhotosOAuthConfig {
    /** Read-only access to the media items a user has explicitly selected via the Picker API —
     * does not grant broad library access. */
    const val SCOPE: String = "https://www.googleapis.com/auth/photospicker.mediaitems.readonly"
}
