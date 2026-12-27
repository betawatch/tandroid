// default package

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class t21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v21 b;

    public /* synthetic */ t21(v21 v21Var, byte b) {
        this.a = b;
        this.b = v21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        v21 v21Var = this.b;
        switch (b) {
            case 0:
                v21Var.u = true;
                v21Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = v21Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    v21Var.n = null;
                }
                v21Var.m = -1L;
                v21Var.r.clear();
                MediaCodec mediaCodec = v21Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    v21Var.g.release();
                    v21Var.g = null;
                }
                v21Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = v21Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    v21Var.d.dispose();
                    v21Var.d = null;
                }
                Surface surface = v21Var.e;
                if (surface != null) {
                    surface.release();
                    v21Var.e = null;
                }
                v21Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", eglBase != null ? eglBase.getEglBaseContext() : null);
                    v21Var.d = create;
                    if (create == null) {
                        throw new IllegalStateException("no SurfaceTextureHelper");
                    }
                    v21Var.e = new Surface(v21Var.d.getSurfaceTexture());
                    v21Var.d.startListening(new u21(v21Var, b2));
                    return;
                } catch (Throwable th) {
                    v21Var.v.b(v21Var.a, th);
                    return;
                }
            default:
                v21Var.t = false;
                if (v21Var.u || v21Var.e == null) {
                    return;
                }
                try {
                    v21Var.a();
                    if (v21Var.f.isEmpty() || v21Var.t || v21Var.u) {
                        return;
                    }
                    v21Var.t = true;
                    v21Var.c.postDelayed(new t21(v21Var, (byte) 2), 16L);
                    return;
                } catch (Throwable th2) {
                    v21Var.v.b(v21Var.a, th2);
                    return;
                }
        }
    }
}
