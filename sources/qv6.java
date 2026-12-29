// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qv6 implements wff {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ dc7 c;
    public final /* synthetic */ MediaController d;

    public /* synthetic */ qv6(MediaController mediaController, int i, dc7 dc7Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = dc7Var;
    }

    @Override // wff
    public final void onError(yff yffVar, Exception exc) {
        switch (this.a) {
            case 0:
                ug4.g(exc, true);
                break;
        }
    }

    @Override // wff
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                MediaController mediaController = this.d;
                mediaController.E();
                ry ryVar = mediaController.P0;
                if (ryVar != null && !ryVar.d) {
                    mediaController.Q0 = true;
                    ryVar.setDrawingReady(true);
                    mediaController.R0.setTag(1);
                    break;
                }
                break;
        }
    }

    @Override // wff
    public final void onSeekFinished(al alVar) {
        byte b = this.a;
    }

    @Override // wff
    public final void onSeekStarted(al alVar) {
        byte b = this.a;
    }

    @Override // wff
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
                    dc7 dc7Var = this.c;
                    if (i == 4 || ((i == 1 || i == 2) && z && dc7Var.b0 >= 0.999f)) {
                        dc7Var.b0 = 1.0f;
                        ex7.f(dc7Var.K1).k(ex7.g2, Integer.valueOf(dc7Var.j1()), 0);
                        if (!mediaController2.Y()) {
                            if (arrayList.isEmpty() || (arrayList.size() <= 1 && dc7.f5(dc7Var.k))) {
                                mediaController2.l(true, mediaController2.C(), dc7.f5(dc7Var.k), false);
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
                    if (mediaController2.m0 != null && sp.w()) {
                        mediaController2.m0.s0(true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // wff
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

    @Override // wff
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override // wff
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
                MediaController mediaController = this.d;
                mediaController.S0 = f2;
                ry ryVar = mediaController.P0;
                if (ryVar != null) {
                    ryVar.a(f2, 0);
                    break;
                }
                break;
        }
    }

    private final void c() {
    }

    private final void b(al alVar) {
    }

    private final void d(al alVar) {
    }

    private final void e(al alVar) {
    }

    private final void f(al alVar) {
    }

    private final void g(al alVar) {
    }

    private final void h(al alVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    private final void a(yff yffVar, Exception exc) {
    }

    @Override // wff
    public final void onRenderedFirstFrame(al alVar) {
        byte b = this.a;
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}
