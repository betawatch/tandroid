// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pr6 implements jlc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ s87 c;
    public final /* synthetic */ MediaController d;

    public /* synthetic */ pr6(MediaController mediaController, int i, s87 s87Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = s87Var;
    }

    @Override // jlc
    public final void onError(llc llcVar, Exception exc) {
        switch (this.a) {
            case 0:
                break;
            default:
                ue4.g(exc, true);
                break;
        }
    }

    @Override // jlc
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                break;
            default:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                MediaController mediaController = this.d;
                mediaController.D();
                ux uxVar = mediaController.M0;
                if (uxVar != null && !uxVar.d) {
                    mediaController.N0 = true;
                    uxVar.setDrawingReady(true);
                    mediaController.O0.setTag(1);
                    break;
                }
                break;
        }
    }

    @Override // jlc
    public final void onSeekFinished(bk bkVar) {
        byte b = this.a;
    }

    @Override // jlc
    public final void onSeekStarted(bk bkVar) {
        byte b = this.a;
    }

    @Override // jlc
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                MediaController mediaController = this.d;
                ArrayList arrayList = mediaController.S0;
                if (i2 == mediaController.n0) {
                    s87 s87Var = this.c;
                    if (i == 4 || ((i == 1 || i == 2) && z && s87Var.b0 >= 0.999f)) {
                        s87Var.b0 = 1.0f;
                        ds7.f(s87Var.K1).k(ds7.e2, Integer.valueOf(s87Var.e1()), 0);
                        if (!mediaController.c0()) {
                            if (arrayList.isEmpty() || (arrayList.size() <= 1 && s87.Q4(s87Var.k))) {
                                mediaController.m(true, mediaController.C(), s87.Q4(s87Var.k), false);
                            } else {
                                mediaController.W(true);
                            }
                        }
                    } else {
                        if (mediaController.j0 != null && mediaController.u0 != 0.0f && (i == 3 || i == 1)) {
                            mediaController.j0.p0((int) (r8.U() * mediaController.u0), false);
                            mediaController.u0 = 0.0f;
                        }
                    }
                    if (mediaController.j0 != null && so.w()) {
                        mediaController.j0.s0(true);
                        break;
                    }
                }
                break;
            default:
                MediaController mediaController2 = this.d;
                if (i2 == mediaController2.n0) {
                    mediaController2.K0(this.c, null, true, z, i);
                    break;
                }
                break;
        }
    }

    @Override // jlc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                return false;
            default:
                if (this.d.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
                    return false;
                }
                PhotoViewer.r0().T2 = surfaceTexture;
                return true;
        }
    }

    @Override // jlc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override // jlc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                break;
            default:
                float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
                MediaController mediaController = this.d;
                mediaController.P0 = f2;
                ux uxVar = mediaController.M0;
                if (uxVar != null) {
                    uxVar.a(f2, 0);
                    break;
                }
                break;
        }
    }

    private final void b() {
    }

    private final void c(bk bkVar) {
    }

    private final void d(bk bkVar) {
    }

    private final void e(bk bkVar) {
    }

    private final void f(bk bkVar) {
    }

    private final void g(bk bkVar) {
    }

    private final void h(bk bkVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    @Override // jlc
    public final void onRenderedFirstFrame(bk bkVar) {
        byte b = this.a;
    }

    private final void a(llc llcVar, Exception exc) {
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}
