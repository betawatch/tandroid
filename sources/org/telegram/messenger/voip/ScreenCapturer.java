package org.telegram.messenger.voip;

import android.content.Intent;
import android.media.projection.MediaProjection;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class ScreenCapturer extends ScreenCapturerAndroid {
    private final MediaProjection.Callback callback;

    public ScreenCapturer(Intent intent, MediaProjection.Callback callback) {
        super(intent, callback);
        this.callback = callback;
    }

    @Override // org.webrtc.ScreenCapturerAndroid, org.webrtc.VideoCapturer
    public synchronized void startCapture(int i, int i2, int i3) {
        if (getMediaProjection() != null) {
            return;
        }
        try {
            super.startCapture(i, i2, i3);
        } catch (Throwable th) {
            rk4.g(th, true);
            this.callback.onStop();
        }
    }
}
