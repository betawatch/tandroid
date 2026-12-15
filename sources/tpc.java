// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public interface tpc {
    void onError(vpc vpcVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(ok okVar);

    void onSeekFinished(ok okVar);

    void onSeekStarted(ok okVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
