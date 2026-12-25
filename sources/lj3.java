// default package

import android.opengl.EGLDisplay;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class lj3 implements nzc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj3 b;

    public /* synthetic */ lj3(pj3 pj3Var, byte b) {
        this.a = b;
        this.b = pj3Var;
    }

    @Override // nzc
    public final void run() {
        byte b = this.a;
        pj3 pj3Var = this.b;
        switch (b) {
            case 0:
                pj3Var.getClass();
                try {
                    z63 z63Var = pj3Var.d;
                    z63Var.getClass();
                    try {
                        bh0 bh0Var = (bh0) z63Var.d;
                        if (bh0Var != null) {
                            bh0Var.c();
                        }
                    } catch (u95 e) {
                        b2e.e("CompositorGlProgram", "Error releasing GL Program", e);
                    }
                    pj3Var.h.b();
                    i1e.l(pj3Var.m, pj3Var.n);
                    break;
                } catch (u95 e2) {
                    b2e.e("DefaultVideoCompositor", "Error releasing GL resources", e2);
                    return;
                }
            case 1:
                pj3Var.c();
                break;
            default:
                EGLDisplay p = i1e.p();
                pj3Var.m = p;
                pj3Var.n = i1e.i(pj3Var.c.n(p, 2, i1e.a), pj3Var.m);
                break;
        }
    }
}
