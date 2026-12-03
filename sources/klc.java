// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
