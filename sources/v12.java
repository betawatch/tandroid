// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v12 implements ft3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v12(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // ft3
    public final void a(eoa eoaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                y12 y12Var = (y12) obj;
                y12Var.w = null;
                if (!z) {
                    y12Var.f = f3;
                    y12Var.c();
                    break;
                } else {
                    y12Var.h = f3;
                    break;
                }
            case 1:
                uq9 uq9Var = (uq9) obj;
                vq9 vq9Var = uq9Var.S;
                if (vq9Var.o0 == eoaVar) {
                    vq9Var.o0 = null;
                    if (!z) {
                        uq9Var.k(f3);
                        break;
                    }
                }
                break;
            default:
                e9b e9bVar = (e9b) obj;
                if (!z) {
                    e9bVar.Q0.setTranslationY(f3);
                    e9bVar.Q0.O = false;
                    e9bVar.s2 = null;
                    e9bVar.t2 = null;
                    break;
                }
                break;
        }
    }
}
