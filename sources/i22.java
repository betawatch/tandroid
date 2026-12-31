// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i22 implements pu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i22(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // pu3
    public final void a(ata ataVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                l22 l22Var = (l22) obj;
                l22Var.w = null;
                if (!z) {
                    l22Var.f = f3;
                    l22Var.c();
                    break;
                } else {
                    l22Var.h = f3;
                    break;
                }
            case 1:
                dv9 dv9Var = (dv9) obj;
                ev9 ev9Var = dv9Var.S;
                if (ev9Var.o0 == ataVar) {
                    ev9Var.o0 = null;
                    if (!z) {
                        dv9Var.k(f3);
                        break;
                    }
                }
                break;
            default:
                neb nebVar = (neb) obj;
                if (!z) {
                    nebVar.Q0.setTranslationY(f3);
                    nebVar.Q0.O = false;
                    nebVar.s2 = null;
                    nebVar.t2 = null;
                    break;
                }
                break;
        }
    }
}
