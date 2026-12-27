// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class u07 implements ake {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ hh7 c;
    public final /* synthetic */ MediaController d;

    public /* synthetic */ u07(MediaController mediaController, int i, hh7 hh7Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = hh7Var;
    }

    @Override // ake
    public final void onError(cke ckeVar, Exception exc) {
        switch (this.a) {
            case 0:
                lk4.g(exc, true);
                break;
        }
    }

    @Override // ake
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                MediaController mediaController = this.d;
                mediaController.E();
                gz gzVar = mediaController.P0;
                if (gzVar != null && !gzVar.d) {
                    mediaController.Q0 = true;
                    gzVar.setDrawingReady(true);
                    mediaController.R0.setTag(1);
                    break;
                }
                break;
        }
    }

    @Override // ake
    public final void onSeekFinished(nl nlVar) {
        byte b = this.a;
    }

    @Override // ake
    public final void onSeekStarted(nl nlVar) {
        byte b = this.a;
    }

    @Override // ake
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                MediaController mediaController = this.d;
                if (i2 == mediaController.q0) {
                    mediaController.F0(this.c, null, true, z, i);
                    break;
                }
                break;
            default:
                MediaController mediaController2 = this.d;
                ArrayList arrayList = mediaController2.V0;
                if (i2 == mediaController2.q0) {
                    hh7 hh7Var = this.c;
                    if (i == 4 || ((i == 1 || i == 2) && z && hh7Var.b0 >= 0.999f)) {
                        hh7Var.b0 = 1.0f;
                        q28.f(hh7Var.K1).k(q28.g2, Integer.valueOf(hh7Var.i1()), 0);
                        if (!mediaController2.Y()) {
                            if (arrayList.isEmpty() || (arrayList.size() <= 1 && hh7.d5(hh7Var.k))) {
                                mediaController2.l(true, mediaController2.C(), hh7.d5(hh7Var.k), false);
                            } else {
                                mediaController2.S(true);
                            }
                        }
                    } else {
                        if (mediaController2.m0 != null && mediaController2.x0 != 0.0f && (i == 3 || i == 1)) {
                            mediaController2.m0.p0((int) (r11.U() * mediaController2.x0), false);
                            mediaController2.x0 = 0.0f;
                        }
                    }
                    if (mediaController2.m0 != null && fq.w()) {
                        mediaController2.m0.s0(true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // ake
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                if (this.d.I0 == null || !PhotoViewer.D0() || PhotoViewer.s0().V2 == null) {
                    return false;
                }
                PhotoViewer.s0().W2 = surfaceTexture;
                return true;
            default:
                return false;
        }
    }

    @Override // ake
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override // ake
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
                MediaController mediaController = this.d;
                mediaController.S0 = f2;
                gz gzVar = mediaController.P0;
                if (gzVar != null) {
                    gzVar.a(f2, 0);
                    break;
                }
                break;
        }
    }

    private final void c() {
    }

    private final void b(nl nlVar) {
    }

    private final void d(nl nlVar) {
    }

    private final void e(nl nlVar) {
    }

    private final void f(nl nlVar) {
    }

    private final void g(nl nlVar) {
    }

    private final void h(nl nlVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    private final void a(cke ckeVar, Exception exc) {
    }

    @Override // ake
    public final void onRenderedFirstFrame(nl nlVar) {
        byte b = this.a;
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}
