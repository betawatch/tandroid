// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public interface pkc {
    void onError(rkc rkcVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(tj tjVar);

    void onSeekFinished(tj tjVar);

    void onSeekStarted(tj tjVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
