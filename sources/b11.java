// default package

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class b11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d11 b;

    public /* synthetic */ b11(d11 d11Var, byte b) {
        this.a = b;
        this.b = d11Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        d11 d11Var = this.b;
        switch (b) {
            case 0:
                d11Var.u = true;
                d11Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = d11Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    d11Var.n = null;
                }
                d11Var.m = -1L;
                d11Var.r.clear();
                MediaCodec mediaCodec = d11Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    d11Var.g.release();
                    d11Var.g = null;
                }
                d11Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = d11Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    d11Var.d.dispose();
                    d11Var.d = null;
                }
                Surface surface = d11Var.e;
                if (surface != null) {
                    surface.release();
                    d11Var.e = null;
                }
                d11Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", eglBase != null ? eglBase.getEglBaseContext() : null);
                    d11Var.d = create;
                    if (create == null) {
                        throw new IllegalStateException("no SurfaceTextureHelper");
                    }
                    d11Var.e = new Surface(d11Var.d.getSurfaceTexture());
                    d11Var.d.startListening(new c11(d11Var, b2));
                    return;
                } catch (Throwable th) {
                    d11Var.v.b(d11Var.a, th);
                    return;
                }
            default:
                d11Var.t = false;
                if (d11Var.u || d11Var.e == null) {
                    return;
                }
                try {
                    d11Var.a();
                    if (d11Var.f.isEmpty() || d11Var.t || d11Var.u) {
                        return;
                    }
                    d11Var.t = true;
                    d11Var.c.postDelayed(new b11(d11Var, (byte) 2), 16L);
                    return;
                } catch (Throwable th2) {
                    d11Var.v.b(d11Var.a, th2);
                    return;
                }
        }
    }
}
