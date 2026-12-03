// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public interface klc {
    void onError(mlc mlcVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(ck ckVar);

    void onSeekFinished(ck ckVar);

    void onSeekStarted(ck ckVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
