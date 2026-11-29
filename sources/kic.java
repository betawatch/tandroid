// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public interface kic {
    void onError(mic micVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(uk ukVar);

    void onSeekFinished(uk ukVar);

    void onSeekStarted(uk ukVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
