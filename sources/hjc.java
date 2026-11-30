// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public interface hjc {
    void onError(jjc jjcVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(uj ujVar);

    void onSeekFinished(uj ujVar);

    void onSeekStarted(uj ujVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
