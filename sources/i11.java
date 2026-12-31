// default package

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class i11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k11 b;

    public /* synthetic */ i11(k11 k11Var, byte b) {
        this.a = b;
        this.b = k11Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        k11 k11Var = this.b;
        switch (b) {
            case 0:
                k11Var.u = true;
                k11Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = k11Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    k11Var.n = null;
                }
                k11Var.m = -1L;
                k11Var.r.clear();
                MediaCodec mediaCodec = k11Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    k11Var.g.release();
                    k11Var.g = null;
                }
                k11Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = k11Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    k11Var.d.dispose();
                    k11Var.d = null;
                }
                Surface surface = k11Var.e;
                if (surface != null) {
                    surface.release();
                    k11Var.e = null;
                }
                k11Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", eglBase != null ? eglBase.getEglBaseContext() : null);
                    k11Var.d = create;
                    if (create == null) {
                        throw new IllegalStateException("no SurfaceTextureHelper");
                    }
                    k11Var.e = new Surface(k11Var.d.getSurfaceTexture());
                    k11Var.d.startListening(new j11(k11Var, b2));
                    return;
                } catch (Throwable th) {
                    k11Var.v.b(k11Var.a, th);
                    return;
                }
            default:
                k11Var.t = false;
                if (k11Var.u || k11Var.e == null) {
                    return;
                }
                try {
                    k11Var.a();
                    if (k11Var.f.isEmpty() || k11Var.t || k11Var.u) {
                        return;
                    }
                    k11Var.t = true;
                    k11Var.c.postDelayed(new i11(k11Var, (byte) 2), 16L);
                    return;
                } catch (Throwable th2) {
                    k11Var.v.b(k11Var.a, th2);
                    return;
                }
        }
    }
}
