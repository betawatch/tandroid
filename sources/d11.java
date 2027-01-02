// default package

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class d11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f11 b;

    public /* synthetic */ d11(f11 f11Var, byte b) {
        this.a = b;
        this.b = f11Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        f11 f11Var = this.b;
        switch (b) {
            case 0:
                f11Var.u = true;
                f11Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = f11Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    f11Var.n = null;
                }
                f11Var.m = -1L;
                f11Var.r.clear();
                MediaCodec mediaCodec = f11Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    f11Var.g.release();
                    f11Var.g = null;
                }
                f11Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = f11Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    f11Var.d.dispose();
                    f11Var.d = null;
                }
                Surface surface = f11Var.e;
                if (surface != null) {
                    surface.release();
                    f11Var.e = null;
                }
                f11Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", eglBase != null ? eglBase.getEglBaseContext() : null);
                    f11Var.d = create;
                    if (create == null) {
                        throw new IllegalStateException("no SurfaceTextureHelper");
                    }
                    f11Var.e = new Surface(f11Var.d.getSurfaceTexture());
                    f11Var.d.startListening(new e11(f11Var, b2));
                    return;
                } catch (Throwable th) {
                    f11Var.v.b(f11Var.a, th);
                    return;
                }
            default:
                f11Var.t = false;
                if (f11Var.u || f11Var.e == null) {
                    return;
                }
                try {
                    f11Var.a();
                    if (f11Var.f.isEmpty() || f11Var.t || f11Var.u) {
                        return;
                    }
                    f11Var.t = true;
                    f11Var.c.postDelayed(new d11(f11Var, (byte) 2), 16L);
                    return;
                } catch (Throwable th2) {
                    f11Var.v.b(f11Var.a, th2);
                    return;
                }
        }
    }
}
