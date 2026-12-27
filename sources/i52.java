// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i52 implements ez3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i52(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // ez3
    public final void a(a8b a8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                l52 l52Var = (l52) obj;
                l52Var.w = null;
                if (!z) {
                    l52Var.f = f3;
                    l52Var.c();
                    break;
                } else {
                    l52Var.h = f3;
                    break;
                }
            case 1:
                y7a y7aVar = (y7a) obj;
                z7a z7aVar = y7aVar.S;
                if (z7aVar.o0 == a8bVar) {
                    z7aVar.o0 = null;
                    if (!z) {
                        y7aVar.k(f3);
                        break;
                    }
                }
                break;
            default:
                nub nubVar = (nub) obj;
                if (!z) {
                    nubVar.Q0.setTranslationY(f3);
                    nubVar.Q0.O = false;
                    nubVar.s2 = null;
                    nubVar.t2 = null;
                    break;
                }
                break;
        }
    }
}
