// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class a17 implements y0d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ qh7 c;
    public final /* synthetic */ MediaController d;

    public /* synthetic */ a17(MediaController mediaController, int i, qh7 qh7Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = qh7Var;
    }

    @Override // y0d
    public final void onError(a1d a1dVar, Exception exc) {
        switch (this.a) {
            case 0:
                rk4.g(exc, true);
                break;
        }
    }

    @Override // y0d
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                MediaController mediaController = this.d;
                mediaController.E();
                iz izVar = mediaController.P0;
                if (izVar != null && !izVar.d) {
                    mediaController.Q0 = true;
                    izVar.setDrawingReady(true);
                    mediaController.R0.setTag(1);
                    break;
                }
                break;
        }
    }

    @Override // y0d
    public final void onSeekFinished(pl plVar) {
        byte b = this.a;
    }

    @Override // y0d
    public final void onSeekStarted(pl plVar) {
        byte b = this.a;
    }

    @Override // y0d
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
                    qh7 qh7Var = this.c;
                    if (i == 4 || ((i == 1 || i == 2) && z && qh7Var.b0 >= 0.999f)) {
                        qh7Var.b0 = 1.0f;
                        v28.f(qh7Var.K1).k(v28.g2, Integer.valueOf(qh7Var.i1()), 0);
                        if (!mediaController2.Y()) {
                            if (arrayList.isEmpty() || (arrayList.size() <= 1 && qh7.d5(qh7Var.k))) {
                                mediaController2.l(true, mediaController2.C(), qh7.d5(qh7Var.k), false);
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
                    if (mediaController2.m0 != null && hq.w()) {
                        mediaController2.m0.s0(true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // y0d
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                if (this.d.I0 == null || !PhotoViewer.D0() || PhotoViewer.r0().V2 == null) {
                    return false;
                }
                PhotoViewer.r0().W2 = surfaceTexture;
                return true;
            default:
                return false;
        }
    }

    @Override // y0d
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override // y0d
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
                MediaController mediaController = this.d;
                mediaController.S0 = f2;
                iz izVar = mediaController.P0;
                if (izVar != null) {
                    izVar.a(f2, 0);
                    break;
                }
                break;
        }
    }

    private final void c() {
    }

    private final void b(pl plVar) {
    }

    private final void d(pl plVar) {
    }

    private final void e(pl plVar) {
    }

    private final void f(pl plVar) {
    }

    private final void g(pl plVar) {
    }

    private final void h(pl plVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    private final void a(a1d a1dVar, Exception exc) {
    }

    @Override // y0d
    public final void onRenderedFirstFrame(pl plVar) {
        byte b = this.a;
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}
