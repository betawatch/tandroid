// default package

import android.opengl.EGLDisplay;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class pd3 implements omf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ td3 b;

    public /* synthetic */ pd3(td3 td3Var, byte b) {
        this.a = b;
        this.b = td3Var;
    }

    @Override // omf
    public final void run() {
        byte b = this.a;
        td3 td3Var = this.b;
        switch (b) {
            case 0:
                td3Var.getClass();
                try {
                    qg2 qg2Var = td3Var.d;
                    qg2Var.getClass();
                    try {
                        yf0 yf0Var = (yf0) qg2Var.d;
                        if (yf0Var != null) {
                            yf0Var.c();
                        }
                    } catch (z05 e) {
                        dog.e("CompositorGlProgram", "Error releasing GL Program", e);
                    }
                    td3Var.h.b();
                    kng.l(td3Var.m, td3Var.n);
                    break;
                } catch (z05 e2) {
                    dog.e("DefaultVideoCompositor", "Error releasing GL resources", e2);
                    return;
                }
            case 1:
                td3Var.c();
                break;
            default:
                EGLDisplay p = kng.p();
                td3Var.m = p;
                td3Var.n = kng.i(td3Var.c.k(p, 2, kng.a), td3Var.m);
                break;
        }
    }
}
