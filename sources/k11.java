// default package

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class k11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m11 b;

    public /* synthetic */ k11(m11 m11Var, byte b) {
        this.a = b;
        this.b = m11Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        m11 m11Var = this.b;
        switch (b) {
            case 0:
                m11Var.u = true;
                m11Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = m11Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    m11Var.n = null;
                }
                m11Var.m = -1L;
                m11Var.r.clear();
                MediaCodec mediaCodec = m11Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    m11Var.g.release();
                    m11Var.g = null;
                }
                m11Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = m11Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    m11Var.d.dispose();
                    m11Var.d = null;
                }
                Surface surface = m11Var.e;
                if (surface != null) {
                    surface.release();
                    m11Var.e = null;
                }
                m11Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", eglBase != null ? eglBase.getEglBaseContext() : null);
                    m11Var.d = create;
                    if (create == null) {
                        throw new IllegalStateException("no SurfaceTextureHelper");
                    }
                    m11Var.e = new Surface(m11Var.d.getSurfaceTexture());
                    m11Var.d.startListening(new l11(m11Var, b2));
                    return;
                } catch (Throwable th) {
                    m11Var.v.b(m11Var.a, th);
                    return;
                }
            default:
                m11Var.t = false;
                if (m11Var.u || m11Var.e == null) {
                    return;
                }
                try {
                    m11Var.a();
                    if (m11Var.f.isEmpty() || m11Var.t || m11Var.u) {
                        return;
                    }
                    m11Var.t = true;
                    m11Var.c.postDelayed(new k11(m11Var, (byte) 2), 16L);
                    return;
                } catch (Throwable th2) {
                    m11Var.v.b(m11Var.a, th2);
                    return;
                }
        }
    }
}
