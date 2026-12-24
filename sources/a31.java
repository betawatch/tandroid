// default package

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class a31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c31 b;

    public /* synthetic */ a31(c31 c31Var, byte b) {
        this.a = b;
        this.b = c31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        c31 c31Var = this.b;
        switch (b) {
            case 0:
                c31Var.u = true;
                c31Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = c31Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    c31Var.n = null;
                }
                c31Var.m = -1L;
                c31Var.r.clear();
                MediaCodec mediaCodec = c31Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    c31Var.g.release();
                    c31Var.g = null;
                }
                c31Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = c31Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    c31Var.d.dispose();
                    c31Var.d = null;
                }
                Surface surface = c31Var.e;
                if (surface != null) {
                    surface.release();
                    c31Var.e = null;
                }
                c31Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", eglBase != null ? eglBase.getEglBaseContext() : null);
                    c31Var.d = create;
                    if (create == null) {
                        throw new IllegalStateException("no SurfaceTextureHelper");
                    }
                    c31Var.e = new Surface(c31Var.d.getSurfaceTexture());
                    c31Var.d.startListening(new b31(c31Var, b2));
                    return;
                } catch (Throwable th) {
                    c31Var.v.b(c31Var.a, th);
                    return;
                }
            default:
                c31Var.t = false;
                if (c31Var.u || c31Var.e == null) {
                    return;
                }
                try {
                    c31Var.a();
                    if (c31Var.f.isEmpty() || c31Var.t || c31Var.u) {
                        return;
                    }
                    c31Var.t = true;
                    c31Var.c.postDelayed(new a31(c31Var, (byte) 2), 16L);
                    return;
                } catch (Throwable th2) {
                    c31Var.v.b(c31Var.a, th2);
                    return;
                }
        }
    }
}
