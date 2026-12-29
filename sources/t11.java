// default package

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class t11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v11 b;

    public /* synthetic */ t11(v11 v11Var, byte b) {
        this.a = b;
        this.b = v11Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        v11 v11Var = this.b;
        switch (b) {
            case 0:
                v11Var.u = true;
                v11Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = v11Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    v11Var.n = null;
                }
                v11Var.m = -1L;
                v11Var.r.clear();
                MediaCodec mediaCodec = v11Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    v11Var.g.release();
                    v11Var.g = null;
                }
                v11Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = v11Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    v11Var.d.dispose();
                    v11Var.d = null;
                }
                Surface surface = v11Var.e;
                if (surface != null) {
                    surface.release();
                    v11Var.e = null;
                }
                v11Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", eglBase != null ? eglBase.getEglBaseContext() : null);
                    v11Var.d = create;
                    if (create == null) {
                        throw new IllegalStateException("no SurfaceTextureHelper");
                    }
                    v11Var.e = new Surface(v11Var.d.getSurfaceTexture());
                    v11Var.d.startListening(new u11(v11Var, b2));
                    return;
                } catch (Throwable th) {
                    v11Var.v.b(v11Var.a, th);
                    return;
                }
            default:
                v11Var.t = false;
                if (v11Var.u || v11Var.e == null) {
                    return;
                }
                try {
                    v11Var.a();
                    if (v11Var.f.isEmpty() || v11Var.t || v11Var.u) {
                        return;
                    }
                    v11Var.t = true;
                    v11Var.c.postDelayed(new t11(v11Var, (byte) 2), 16L);
                    return;
                } catch (Throwable th2) {
                    v11Var.v.b(v11Var.a, th2);
                    return;
                }
        }
    }
}
