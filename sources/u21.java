// default package

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class u21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w21 b;

    public /* synthetic */ u21(w21 w21Var, byte b) {
        this.a = b;
        this.b = w21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        w21 w21Var = this.b;
        switch (b) {
            case 0:
                w21Var.u = true;
                w21Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = w21Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    w21Var.n = null;
                }
                w21Var.m = -1L;
                w21Var.r.clear();
                MediaCodec mediaCodec = w21Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    w21Var.g.release();
                    w21Var.g = null;
                }
                w21Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = w21Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    w21Var.d.dispose();
                    w21Var.d = null;
                }
                Surface surface = w21Var.e;
                if (surface != null) {
                    surface.release();
                    w21Var.e = null;
                }
                w21Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", eglBase != null ? eglBase.getEglBaseContext() : null);
                    w21Var.d = create;
                    if (create == null) {
                        throw new IllegalStateException("no SurfaceTextureHelper");
                    }
                    w21Var.e = new Surface(w21Var.d.getSurfaceTexture());
                    w21Var.d.startListening(new v21(w21Var, b2));
                    return;
                } catch (Throwable th) {
                    w21Var.v.b(w21Var.a, th);
                    return;
                }
            default:
                w21Var.t = false;
                if (w21Var.u || w21Var.e == null) {
                    return;
                }
                try {
                    w21Var.a();
                    if (w21Var.f.isEmpty() || w21Var.t || w21Var.u) {
                        return;
                    }
                    w21Var.t = true;
                    w21Var.c.postDelayed(new u21(w21Var, (byte) 2), 16L);
                    return;
                } catch (Throwable th2) {
                    w21Var.v.b(w21Var.a, th2);
                    return;
                }
        }
    }
}
