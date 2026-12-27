// default package

import android.opengl.EGLDisplay;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ej3 implements eke {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij3 b;

    public /* synthetic */ ej3(ij3 ij3Var, byte b) {
        this.a = b;
        this.b = ij3Var;
    }

    @Override // eke
    public final void run() {
        byte b = this.a;
        ij3 ij3Var = this.b;
        switch (b) {
            case 0:
                ij3Var.getClass();
                try {
                    t63 t63Var = ij3Var.d;
                    t63Var.getClass();
                    try {
                        yg0 yg0Var = (yg0) t63Var.d;
                        if (yg0Var != null) {
                            yg0Var.c();
                        }
                    } catch (q95 e) {
                        rmf.e("CompositorGlProgram", "Error releasing GL Program", e);
                    }
                    ij3Var.h.b();
                    ylf.l(ij3Var.m, ij3Var.n);
                    break;
                } catch (q95 e2) {
                    rmf.e("DefaultVideoCompositor", "Error releasing GL resources", e2);
                    return;
                }
            case 1:
                ij3Var.c();
                break;
            default:
                EGLDisplay p = ylf.p();
                ij3Var.m = p;
                ij3Var.n = ylf.i(ij3Var.c.b(p, 2, ylf.a), ij3Var.m);
                break;
        }
    }
}
