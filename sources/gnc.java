// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public interface gnc {
    void onError(inc incVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(ik ikVar);

    void onSeekFinished(ik ikVar);

    void onSeekStarted(ik ikVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
