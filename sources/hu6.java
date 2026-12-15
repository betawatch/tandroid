// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hu6 implements tpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ bb7 c;
    public final /* synthetic */ MediaController d;

    public /* synthetic */ hu6(MediaController mediaController, int i, bb7 bb7Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = bb7Var;
    }

    @Override // tpc
    public final void onError(vpc vpcVar, Exception exc) {
        switch (this.a) {
            case 0:
                cg4.g(exc, true);
                break;
        }
    }

    @Override // tpc
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                MediaController mediaController = this.d;
                mediaController.E();
                gy gyVar = mediaController.M0;
                if (gyVar != null && !gyVar.d) {
                    mediaController.N0 = true;
                    gyVar.setDrawingReady(true);
                    mediaController.O0.setTag(1);
                    break;
                }
                break;
        }
    }

    @Override // tpc
    public final void onSeekFinished(ok okVar) {
        byte b = this.a;
    }

    @Override // tpc
    public final void onSeekStarted(ok okVar) {
        byte b = this.a;
    }

    @Override // tpc
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                MediaController mediaController = this.d;
                if (i2 == mediaController.n0) {
                    mediaController.F0(this.c, null, true, z, i);
                    break;
                }
                break;
            default:
                MediaController mediaController2 = this.d;
                ArrayList arrayList = mediaController2.S0;
                if (i2 == mediaController2.n0) {
                    bb7 bb7Var = this.c;
                    if (i == 4 || ((i == 1 || i == 2) && z && bb7Var.b0 >= 0.999f)) {
                        bb7Var.b0 = 1.0f;
                        sv7.f(bb7Var.K1).k(sv7.g2, Integer.valueOf(bb7Var.f1()), 0);
                        if (!mediaController2.Y()) {
                            if (arrayList.isEmpty() || (arrayList.size() <= 1 && bb7.T4(bb7Var.k))) {
                                mediaController2.l(true, mediaController2.C(), bb7.T4(bb7Var.k), false);
                            } else {
                                mediaController2.S(true);
                            }
                        }
                    } else {
                        if (mediaController2.j0 != null && mediaController2.u0 != 0.0f && (i == 3 || i == 1)) {
                            mediaController2.j0.p0((int) (r11.U() * mediaController2.u0), false);
                            mediaController2.u0 = 0.0f;
                        }
                    }
                    if (mediaController2.j0 != null && gp.w()) {
                        mediaController2.j0.s0(true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // tpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                if (this.d.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
                    return false;
                }
                PhotoViewer.r0().T2 = surfaceTexture;
                return true;
            default:
                return false;
        }
    }

    @Override // tpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override // tpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
                MediaController mediaController = this.d;
                mediaController.P0 = f2;
                gy gyVar = mediaController.M0;
                if (gyVar != null) {
                    gyVar.a(f2, 0);
                    break;
                }
                break;
        }
    }

    private final void c() {
    }

    private final void b(ok okVar) {
    }

    private final void d(ok okVar) {
    }

    private final void e(ok okVar) {
    }

    private final void f(ok okVar) {
    }

    private final void g(ok okVar) {
    }

    private final void h(ok okVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    private final void a(vpc vpcVar, Exception exc) {
    }

    @Override // tpc
    public final void onRenderedFirstFrame(ok okVar) {
        byte b = this.a;
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}
