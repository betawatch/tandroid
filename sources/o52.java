// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class o52 implements jz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o52(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // jz3
    public final void a(h8b h8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                r52 r52Var = (r52) obj;
                r52Var.w = null;
                if (!z) {
                    r52Var.f = f3;
                    r52Var.c();
                    break;
                } else {
                    r52Var.h = f3;
                    break;
                }
            case 1:
                e8a e8aVar = (e8a) obj;
                f8a f8aVar = e8aVar.S;
                if (f8aVar.o0 == h8bVar) {
                    f8aVar.o0 = null;
                    if (!z) {
                        e8aVar.k(f3);
                        break;
                    }
                }
                break;
            default:
                uub uubVar = (uub) obj;
                if (!z) {
                    uubVar.Q0.setTranslationY(f3);
                    uubVar.Q0.O = false;
                    uubVar.s2 = null;
                    uubVar.t2 = null;
                    break;
                }
                break;
        }
    }
}
