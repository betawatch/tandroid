// default package

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class f11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h11 b;

    public /* synthetic */ f11(h11 h11Var, byte b) {
        this.a = b;
        this.b = h11Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        h11 h11Var = this.b;
        switch (b) {
            case 0:
                h11Var.u = true;
                h11Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = h11Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    h11Var.n = null;
                }
                h11Var.m = -1L;
                h11Var.r.clear();
                MediaCodec mediaCodec = h11Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    h11Var.g.release();
                    h11Var.g = null;
                }
                h11Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = h11Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    h11Var.d.dispose();
                    h11Var.d = null;
                }
                Surface surface = h11Var.e;
                if (surface != null) {
                    surface.release();
                    h11Var.e = null;
                }
                h11Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", eglBase != null ? eglBase.getEglBaseContext() : null);
                    h11Var.d = create;
                    if (create == null) {
                        throw new IllegalStateException("no SurfaceTextureHelper");
                    }
                    h11Var.e = new Surface(h11Var.d.getSurfaceTexture());
                    h11Var.d.startListening(new g11(h11Var, b2));
                    return;
                } catch (Throwable th) {
                    h11Var.v.b(h11Var.a, th);
                    return;
                }
            default:
                h11Var.t = false;
                if (h11Var.u || h11Var.e == null) {
                    return;
                }
                try {
                    h11Var.a();
                    if (h11Var.f.isEmpty() || h11Var.t || h11Var.u) {
                        return;
                    }
                    h11Var.t = true;
                    h11Var.c.postDelayed(new f11(h11Var, (byte) 2), 16L);
                    return;
                } catch (Throwable th2) {
                    h11Var.v.b(h11Var.a, th2);
                    return;
                }
        }
    }
}
