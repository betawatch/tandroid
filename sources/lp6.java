// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lp6 implements ynf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ n57 c;
    public final /* synthetic */ MediaController d;

    public /* synthetic */ lp6(MediaController mediaController, int i, n57 n57Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = n57Var;
    }

    @Override // ynf
    public final void onError(aof aofVar, Exception exc) {
        switch (this.a) {
            case 0:
                xc4.g(exc, true);
                break;
        }
    }

    @Override // ynf
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                MediaController mediaController = this.d;
                mediaController.E();
                my myVar = mediaController.P0;
                if (myVar != null && !myVar.d) {
                    mediaController.Q0 = true;
                    myVar.setDrawingReady(true);
                    mediaController.R0.setTag(1);
                    break;
                }
                break;
        }
    }

    @Override // ynf
    public final void onSeekFinished(cl clVar) {
        byte b = this.a;
    }

    @Override // ynf
    public final void onSeekStarted(cl clVar) {
        byte b = this.a;
    }

    @Override // ynf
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
                    n57 n57Var = this.c;
                    if (i == 4 || ((i == 1 || i == 2) && z && n57Var.b0 >= 0.999f)) {
                        n57Var.b0 = 1.0f;
                        jq7.f(n57Var.K1).k(jq7.g2, Integer.valueOf(n57Var.j1()), 0);
                        if (!mediaController2.Y()) {
                            if (arrayList.isEmpty() || (arrayList.size() <= 1 && n57.f5(n57Var.k))) {
                                mediaController2.l(true, mediaController2.C(), n57.f5(n57Var.k), false);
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

    @Override // ynf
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

    @Override // ynf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override // ynf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
                MediaController mediaController = this.d;
                mediaController.S0 = f2;
                my myVar = mediaController.P0;
                if (myVar != null) {
                    myVar.a(f2, 0);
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

    @Override // ynf
    public final void onRenderedFirstFrame(cl clVar) {
        byte b = this.a;
    }

    private final void a(aof aofVar, Exception exc) {
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}
