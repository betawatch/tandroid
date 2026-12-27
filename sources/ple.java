// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public interface ple {
    void onError(rle rleVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(nl nlVar);

    void onSeekFinished(nl nlVar);

    void onSeekStarted(nl nlVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
