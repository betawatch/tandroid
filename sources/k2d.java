// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public interface k2d {
    void onError(m2d m2dVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(pl plVar);

    void onSeekFinished(pl plVar);

    void onSeekStarted(pl plVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
