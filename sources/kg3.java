// default package

import android.opengl.EGLDisplay;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class kg3 implements lef {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og3 b;

    public /* synthetic */ kg3(og3 og3Var, byte b) {
        this.a = b;
        this.b = og3Var;
    }

    @Override // lef
    public final void run() {
        byte b = this.a;
        og3 og3Var = this.b;
        switch (b) {
            case 0:
                og3Var.getClass();
                try {
                    cl2 cl2Var = og3Var.d;
                    cl2Var.getClass();
                    try {
                        fg0 fg0Var = (fg0) cl2Var.d;
                        if (fg0Var != null) {
                            fg0Var.c();
                        }
                    } catch (p55 e) {
                        tgg.e("CompositorGlProgram", "Error releasing GL Program", e);
                    }
                    og3Var.h.b();
                    agg.l(og3Var.m, og3Var.n);
                    break;
                } catch (p55 e2) {
                    tgg.e("DefaultVideoCompositor", "Error releasing GL resources", e2);
                    return;
                }
            case 1:
                og3Var.c();
                break;
            default:
                EGLDisplay p = agg.p();
                og3Var.m = p;
                og3Var.n = agg.i(og3Var.c.d(p, 2, agg.a), og3Var.m);
                break;
        }
    }
}
