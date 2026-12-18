// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class e07 implements zzc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ug7 c;
    public final /* synthetic */ MediaController d;

    public /* synthetic */ e07(MediaController mediaController, int i, ug7 ug7Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = ug7Var;
    }

    @Override // zzc
    public final void onError(b0d b0dVar, Exception exc) {
        switch (this.a) {
            case 0:
                pj4.g(exc, true);
                break;
        }
    }

    @Override // zzc
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                MediaController mediaController = this.d;
                mediaController.E();
                iy iyVar = mediaController.P0;
                if (iyVar != null && !iyVar.d) {
                    mediaController.Q0 = true;
                    iyVar.setDrawingReady(true);
                    mediaController.R0.setTag(1);
                    break;
                }
                break;
        }
    }

    @Override // zzc
    public final void onSeekFinished(pk pkVar) {
        byte b = this.a;
    }

    @Override // zzc
    public final void onSeekStarted(pk pkVar) {
        byte b = this.a;
    }

    @Override // zzc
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
                    ug7 ug7Var = this.c;
                    if (i == 4 || ((i == 1 || i == 2) && z && ug7Var.b0 >= 0.999f)) {
                        ug7Var.b0 = 1.0f;
                        v18.f(ug7Var.K1).k(v18.g2, Integer.valueOf(ug7Var.f1()), 0);
                        if (!mediaController2.Y()) {
                            if (arrayList.isEmpty() || (arrayList.size() <= 1 && ug7.W4(ug7Var.k))) {
                                mediaController2.l(true, mediaController2.C(), ug7.W4(ug7Var.k), false);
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
                    if (mediaController2.m0 != null && hp.w()) {
                        mediaController2.m0.s0(true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // zzc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                if (this.d.I0 == null || !PhotoViewer.C0() || PhotoViewer.q0().V2 == null) {
                    return false;
                }
                PhotoViewer.q0().W2 = surfaceTexture;
                return true;
            default:
                return false;
        }
    }

    @Override // zzc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override // zzc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
                MediaController mediaController = this.d;
                mediaController.S0 = f2;
                iy iyVar = mediaController.P0;
                if (iyVar != null) {
                    iyVar.a(f2, 0);
                    break;
                }
                break;
        }
    }

    private final void c() {
    }

    private final void b(pk pkVar) {
    }

    private final void d(pk pkVar) {
    }

    private final void e(pk pkVar) {
    }

    private final void f(pk pkVar) {
    }

    private final void g(pk pkVar) {
    }

    private final void h(pk pkVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    @Override // zzc
    public final void onRenderedFirstFrame(pk pkVar) {
        byte b = this.a;
    }

    private final void a(b0d b0dVar, Exception exc) {
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}
