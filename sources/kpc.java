// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public interface kpc {
    void onError(mpc mpcVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(ok okVar);

    void onSeekFinished(ok okVar);

    void onSeekStarted(ok okVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
