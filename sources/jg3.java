// default package

import android.opengl.EGLDisplay;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class jg3 implements paf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ng3 b;

    public /* synthetic */ jg3(ng3 ng3Var, byte b) {
        this.a = b;
        this.b = ng3Var;
    }

    @Override // paf
    public final void run() {
        byte b = this.a;
        ng3 ng3Var = this.b;
        switch (b) {
            case 0:
                ng3Var.getClass();
                try {
                    bl2 bl2Var = ng3Var.d;
                    bl2Var.getClass();
                    try {
                        fg0 fg0Var = (fg0) bl2Var.d;
                        if (fg0Var != null) {
                            fg0Var.c();
                        }
                    } catch (o55 e) {
                        cdg.e("CompositorGlProgram", "Error releasing GL Program", e);
                    }
                    ng3Var.h.b();
                    ncg.l(ng3Var.m, ng3Var.n);
                    break;
                } catch (o55 e2) {
                    cdg.e("DefaultVideoCompositor", "Error releasing GL resources", e2);
                    return;
                }
            case 1:
                ng3Var.c();
                break;
            default:
                EGLDisplay p = ncg.p();
                ng3Var.m = p;
                ng3Var.n = ncg.i(ng3Var.c.d(p, 2, ncg.a), ng3Var.m);
                break;
        }
    }
}
