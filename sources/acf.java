// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public interface acf {
    void onError(ccf ccfVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(al alVar);

    void onSeekFinished(al alVar);

    void onSeekStarted(al alVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
