// default package

import android.opengl.EGLDisplay;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class te3 implements omf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xe3 b;

    public /* synthetic */ te3(xe3 xe3Var, byte b) {
        this.a = b;
        this.b = xe3Var;
    }

    @Override // omf
    public final void run() {
        byte b = this.a;
        xe3 xe3Var = this.b;
        switch (b) {
            case 0:
                xe3Var.getClass();
                try {
                    oh2 oh2Var = xe3Var.d;
                    oh2Var.getClass();
                    try {
                        zf0 zf0Var = (zf0) oh2Var.d;
                        if (zf0Var != null) {
                            zf0Var.c();
                        }
                    } catch (v25 e) {
                        log.e("CompositorGlProgram", "Error releasing GL Program", e);
                    }
                    xe3Var.h.b();
                    wng.l(xe3Var.m, xe3Var.n);
                    break;
                } catch (v25 e2) {
                    log.e("DefaultVideoCompositor", "Error releasing GL resources", e2);
                    return;
                }
            case 1:
                xe3Var.c();
                break;
            default:
                EGLDisplay p = wng.p();
                xe3Var.m = p;
                xe3Var.n = wng.i(xe3Var.c.m(p, 2, wng.a), xe3Var.m);
                break;
        }
    }
}
