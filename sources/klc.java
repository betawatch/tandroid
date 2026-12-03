// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public interface klc {
    void onError(mlc mlcVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(bk bkVar);

    void onSeekFinished(bk bkVar);

    void onSeekStarted(bk bkVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
