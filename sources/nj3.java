// default package

import android.opengl.EGLDisplay;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class nj3 implements z0d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj3 b;

    public /* synthetic */ nj3(rj3 rj3Var, byte b) {
        this.a = b;
        this.b = rj3Var;
    }

    @Override // z0d
    public final void run() {
        byte b = this.a;
        rj3 rj3Var = this.b;
        switch (b) {
            case 0:
                rj3Var.getClass();
                try {
                    b73 b73Var = rj3Var.d;
                    b73Var.getClass();
                    try {
                        bh0 bh0Var = (bh0) b73Var.d;
                        if (bh0Var != null) {
                            bh0Var.c();
                        }
                    } catch (w95 e) {
                        j3e.e("CompositorGlProgram", "Error releasing GL Program", e);
                    }
                    rj3Var.h.b();
                    q2e.l(rj3Var.m, rj3Var.n);
                    break;
                } catch (w95 e2) {
                    j3e.e("DefaultVideoCompositor", "Error releasing GL resources", e2);
                    return;
                }
            case 1:
                rj3Var.c();
                break;
            default:
                EGLDisplay p = q2e.p();
                rj3Var.m = p;
                rj3Var.n = q2e.i(rj3Var.c.n(p, 2, q2e.a), rj3Var.m);
                break;
        }
    }
}
