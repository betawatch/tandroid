// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qr6 implements klc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ t87 c;
    public final /* synthetic */ MediaController d;

    public /* synthetic */ qr6(MediaController mediaController, int i, t87 t87Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = t87Var;
    }

    @Override // klc
    public final void onError(mlc mlcVar, Exception exc) {
        switch (this.a) {
            case 0:
                break;
            default:
                ve4.g(exc, true);
                break;
        }
    }

    @Override // klc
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

    @Override // klc
    public final void onSeekFinished(bk bkVar) {
        byte b = this.a;
    }

    @Override // klc
    public final void onSeekStarted(bk bkVar) {
        byte b = this.a;
    }

    @Override // klc
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                MediaController mediaController = this.d;
                ArrayList arrayList = mediaController.S0;
                if (i2 == mediaController.n0) {
                    t87 t87Var = this.c;
                    if (i == 4 || ((i == 1 || i == 2) && z && t87Var.b0 >= 0.999f)) {
                        t87Var.b0 = 1.0f;
                        es7.f(t87Var.K1).k(es7.e2, Integer.valueOf(t87Var.e1()), 0);
                        if (!mediaController.c0()) {
                            if (arrayList.isEmpty() || (arrayList.size() <= 1 && t87.Q4(t87Var.k))) {
                                mediaController.m(true, mediaController.C(), t87.Q4(t87Var.k), false);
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

    @Override // klc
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

    @Override // klc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override // klc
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

    @Override // klc
    public final void onRenderedFirstFrame(bk bkVar) {
        byte b = this.a;
    }

    private final void a(mlc mlcVar, Exception exc) {
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}
