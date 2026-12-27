// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public interface ake {
    void onError(cke ckeVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(nl nlVar);

    void onSeekFinished(nl nlVar);

    void onSeekStarted(nl nlVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
