// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public interface boc {
    void onError(doc docVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(ok okVar);

    void onSeekFinished(ok okVar);

    void onSeekStarted(ok okVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
