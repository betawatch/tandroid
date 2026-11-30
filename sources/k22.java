// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k22 implements dt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k22(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // dt3
    public final void a(pta ptaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                n22 n22Var = (n22) obj;
                n22Var.w = null;
                if (!z) {
                    n22Var.f = f3;
                    n22Var.c();
                    break;
                } else {
                    n22Var.h = f3;
                    break;
                }
            case 1:
                uu9 uu9Var = (uu9) obj;
                vu9 vu9Var = uu9Var.P;
                if (vu9Var.l0 == ptaVar) {
                    vu9Var.l0 = null;
                    if (!z) {
                        uu9Var.k(f3);
                        break;
                    }
                }
                break;
            default:
                qfb qfbVar = (qfb) obj;
                if (!z) {
                    qfbVar.N0.setTranslationY(f3);
                    qfbVar.N0.L = false;
                    qfbVar.p2 = null;
                    qfbVar.q2 = null;
                    break;
                }
                break;
        }
    }
}
