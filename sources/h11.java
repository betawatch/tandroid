// default package

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class h11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j11 b;

    public /* synthetic */ h11(j11 j11Var, byte b) {
        this.a = b;
        this.b = j11Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        j11 j11Var = this.b;
        switch (b) {
            case 0:
                j11Var.u = true;
                j11Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = j11Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    j11Var.n = null;
                }
                j11Var.m = -1L;
                j11Var.r.clear();
                MediaCodec mediaCodec = j11Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    j11Var.g.release();
                    j11Var.g = null;
                }
                j11Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = j11Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    j11Var.d.dispose();
                    j11Var.d = null;
                }
                Surface surface = j11Var.e;
                if (surface != null) {
                    surface.release();
                    j11Var.e = null;
                }
                j11Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", eglBase != null ? eglBase.getEglBaseContext() : null);
                    j11Var.d = create;
                    if (create == null) {
                        throw new IllegalStateException("no SurfaceTextureHelper");
                    }
                    j11Var.e = new Surface(j11Var.d.getSurfaceTexture());
                    j11Var.d.startListening(new i11(j11Var, b2));
                    return;
                } catch (Throwable th) {
                    j11Var.v.b(j11Var.a, th);
                    return;
                }
            default:
                j11Var.t = false;
                if (j11Var.u || j11Var.e == null) {
                    return;
                }
                try {
                    j11Var.a();
                    if (j11Var.f.isEmpty() || j11Var.t || j11Var.u) {
                        return;
                    }
                    j11Var.t = true;
                    j11Var.c.postDelayed(new h11(j11Var, (byte) 2), 16L);
                    return;
                } catch (Throwable th2) {
                    j11Var.v.b(j11Var.a, th2);
                    return;
                }
        }
    }
}
