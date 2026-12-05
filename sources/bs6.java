// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bs6 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e97 c;
    public final /* synthetic */ MediaController d;

    public /* synthetic */ bs6(MediaController mediaController, int i, e97 e97Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = e97Var;
    }

    @Override // zmc
    public final void onError(bnc bncVar, Exception exc) {
        switch (this.a) {
            case 0:
                break;
            default:
                ef4.g(exc, true);
                break;
        }
    }

    @Override // zmc
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                break;
            default:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                MediaController mediaController = this.d;
                mediaController.E();
                vx vxVar = mediaController.M0;
                if (vxVar != null && !vxVar.d) {
                    mediaController.N0 = true;
                    vxVar.setDrawingReady(true);
                    mediaController.O0.setTag(1);
                    break;
                }
                break;
        }
    }

    @Override // zmc
    public final void onSeekFinished(ck ckVar) {
        byte b = this.a;
    }

    @Override // zmc
    public final void onSeekStarted(ck ckVar) {
        byte b = this.a;
    }

    @Override // zmc
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                MediaController mediaController = this.d;
                ArrayList arrayList = mediaController.S0;
                if (i2 == mediaController.n0) {
                    e97 e97Var = this.c;
                    if (i == 4 || ((i == 1 || i == 2) && z && e97Var.b0 >= 0.999f)) {
                        e97Var.b0 = 1.0f;
                        rt7.f(e97Var.K1).k(rt7.g2, Integer.valueOf(e97Var.f1()), 0);
                        if (!mediaController.d0()) {
                            if (arrayList.isEmpty() || (arrayList.size() <= 1 && e97.R4(e97Var.k))) {
                                mediaController.m(true, mediaController.D(), e97.R4(e97Var.k), false);
                            } else {
                                mediaController.X(true);
                            }
                        }
                    } else {
                        if (mediaController.j0 != null && mediaController.u0 != 0.0f && (i == 3 || i == 1)) {
                            mediaController.j0.p0((int) (r8.U() * mediaController.u0), false);
                            mediaController.u0 = 0.0f;
                        }
                    }
                    if (mediaController.j0 != null && to.w()) {
                        mediaController.j0.s0(true);
                        break;
                    }
                }
                break;
            default:
                MediaController mediaController2 = this.d;
                if (i2 == mediaController2.n0) {
                    mediaController2.L0(this.c, null, true, z, i);
                    break;
                }
                break;
        }
    }

    @Override // zmc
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

    @Override // zmc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override // zmc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                break;
            default:
                float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
                MediaController mediaController = this.d;
                mediaController.P0 = f2;
                vx vxVar = mediaController.M0;
                if (vxVar != null) {
                    vxVar.a(f2, 0);
                    break;
                }
                break;
        }
    }

    private final void b() {
    }

    private final void c(ck ckVar) {
    }

    private final void d(ck ckVar) {
    }

    private final void e(ck ckVar) {
    }

    private final void f(ck ckVar) {
    }

    private final void g(ck ckVar) {
    }

    private final void h(ck ckVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    @Override // zmc
    public final void onRenderedFirstFrame(ck ckVar) {
        byte b = this.a;
    }

    private final void a(bnc bncVar, Exception exc) {
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}
