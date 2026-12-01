// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public interface mkc {
    void onError(okc okcVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(tj tjVar);

    void onSeekFinished(tj tjVar);

    void onSeekStarted(tj tjVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
