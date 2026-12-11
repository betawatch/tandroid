// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public interface rnc {
    void onError(tnc tncVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(nk nkVar);

    void onSeekFinished(nk nkVar);

    void onSeekStarted(nk nkVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
