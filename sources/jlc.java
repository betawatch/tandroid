// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public interface jlc {
    void onError(llc llcVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(bk bkVar);

    void onSeekFinished(bk bkVar);

    void onSeekStarted(bk bkVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
