// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s32 implements zu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // zu3
    public final void a(zxa zxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                v32 v32Var = (v32) obj;
                v32Var.w = null;
                if (!z) {
                    v32Var.f = f3;
                    v32Var.c();
                    break;
                } else {
                    v32Var.h = f3;
                    break;
                }
            case 1:
                ty9 ty9Var = (ty9) obj;
                uy9 uy9Var = ty9Var.P;
                if (uy9Var.l0 == zxaVar) {
                    uy9Var.l0 = null;
                    if (!z) {
                        ty9Var.k(f3);
                        break;
                    }
                }
                break;
            default:
                bkb bkbVar = (bkb) obj;
                if (!z) {
                    bkbVar.N0.setTranslationY(f3);
                    bkbVar.N0.L = false;
                    bkbVar.p2 = null;
                    bkbVar.q2 = null;
                    break;
                }
                break;
        }
    }
}
