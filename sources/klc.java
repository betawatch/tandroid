// default package

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
