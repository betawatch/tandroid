// default package

import android.opengl.EGLDisplay;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ii3 implements oyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi3 b;

    public /* synthetic */ ii3(mi3 mi3Var, byte b) {
        this.a = b;
        this.b = mi3Var;
    }

    @Override // oyc
    public final void run() {
        byte b = this.a;
        mi3 mi3Var = this.b;
        switch (b) {
            case 0:
                mi3Var.getClass();
                try {
                    re3 re3Var = mi3Var.d;
                    re3Var.getClass();
                    try {
                        ag0 ag0Var = (ag0) re3Var.d;
                        if (ag0Var != null) {
                            ag0Var.c();
                        }
                    } catch (n85 e) {
                        v0e.e("CompositorGlProgram", "Error releasing GL Program", e);
                    }
                    mi3Var.h.b();
                    c0e.l(mi3Var.m, mi3Var.n);
                    break;
                } catch (n85 e2) {
                    v0e.e("DefaultVideoCompositor", "Error releasing GL resources", e2);
                    return;
                }
            case 1:
                mi3Var.c();
                break;
            default:
                EGLDisplay p = c0e.p();
                mi3Var.m = p;
                mi3Var.n = c0e.i(mi3Var.c.b(p, 2, c0e.a), mi3Var.m);
                break;
        }
    }
}
