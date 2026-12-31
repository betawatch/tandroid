// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tr6 implements znf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ z77 c;
    public final /* synthetic */ MediaController d;

    public /* synthetic */ tr6(MediaController mediaController, int i, z77 z77Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = z77Var;
    }

    @Override // znf
    public final void onError(bof bofVar, Exception exc) {
        switch (this.a) {
            case 0:
                qe4.g(exc, true);
                break;
        }
    }

    @Override // znf
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                MediaController mediaController = this.d;
                mediaController.E();
                ny nyVar = mediaController.P0;
                if (nyVar != null && !nyVar.d) {
                    mediaController.Q0 = true;
                    nyVar.setDrawingReady(true);
                    mediaController.R0.setTag(1);
                    break;
                }
                break;
        }
    }

    @Override // znf
    public final void onSeekFinished(cl clVar) {
        byte b = this.a;
    }

    @Override // znf
    public final void onSeekStarted(cl clVar) {
        byte b = this.a;
    }

    @Override // znf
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
                    z77 z77Var = this.c;
                    if (i == 4 || ((i == 1 || i == 2) && z && z77Var.b0 >= 0.999f)) {
                        z77Var.b0 = 1.0f;
                        ws7.f(z77Var.K1).k(ws7.g2, Integer.valueOf(z77Var.j1()), 0);
                        if (!mediaController2.Y()) {
                            if (arrayList.isEmpty() || (arrayList.size() <= 1 && z77.f5(z77Var.k))) {
                                mediaController2.l(true, mediaController2.C(), z77.f5(z77Var.k), false);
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
                    if (mediaController2.m0 != null && up.x()) {
                        mediaController2.m0.s0(true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // znf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                if (this.d.I0 == null || !PhotoViewer.B0() || PhotoViewer.q0().V2 == null) {
                    return false;
                }
                PhotoViewer.q0().W2 = surfaceTexture;
                return true;
            default:
                return false;
        }
    }

    @Override // znf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override // znf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
                MediaController mediaController = this.d;
                mediaController.S0 = f2;
                ny nyVar = mediaController.P0;
                if (nyVar != null) {
                    nyVar.a(f2, 0);
                    break;
                }
                break;
        }
    }

    private final void c() {
    }

    private final void b(cl clVar) {
    }

    private final void d(cl clVar) {
    }

    private final void e(cl clVar) {
    }

    private final void f(cl clVar) {
    }

    private final void g(cl clVar) {
    }

    private final void h(cl clVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    @Override // znf
    public final void onRenderedFirstFrame(cl clVar) {
        byte b = this.a;
    }

    private final void a(bof bofVar, Exception exc) {
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}
