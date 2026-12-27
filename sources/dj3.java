// default package

import android.opengl.EGLDisplay;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class dj3 implements pie {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj3 b;

    public /* synthetic */ dj3(hj3 hj3Var, byte b) {
        this.a = b;
        this.b = hj3Var;
    }

    @Override // pie
    public final void run() {
        byte b = this.a;
        hj3 hj3Var = this.b;
        switch (b) {
            case 0:
                hj3Var.getClass();
                try {
                    s63 s63Var = hj3Var.d;
                    s63Var.getClass();
                    try {
                        yg0 yg0Var = (yg0) s63Var.d;
                        if (yg0Var != null) {
                            yg0Var.c();
                        }
                    } catch (p95 e) {
                        flf.e("CompositorGlProgram", "Error releasing GL Program", e);
                    }
                    hj3Var.h.b();
                    qkf.l(hj3Var.m, hj3Var.n);
                    break;
                } catch (p95 e2) {
                    flf.e("DefaultVideoCompositor", "Error releasing GL resources", e2);
                    return;
                }
            case 1:
                hj3Var.c();
                break;
            default:
                EGLDisplay p = qkf.p();
                hj3Var.m = p;
                hj3Var.n = qkf.i(hj3Var.c.b(p, 2, qkf.a), hj3Var.m);
                break;
        }
    }
}
