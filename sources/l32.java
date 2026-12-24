// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l32 implements rv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // rv3
    public final void a(l1b l1bVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                o32 o32Var = (o32) obj;
                o32Var.w = null;
                if (!z) {
                    o32Var.f = f3;
                    o32Var.c();
                    break;
                } else {
                    o32Var.h = f3;
                    break;
                }
            case 1:
                x1a x1aVar = (x1a) obj;
                y1a y1aVar = x1aVar.P;
                if (y1aVar.l0 == l1bVar) {
                    y1aVar.l0 = null;
                    if (!z) {
                        x1aVar.k(f3);
                        break;
                    }
                }
                break;
            default:
                xnb xnbVar = (xnb) obj;
                if (!z) {
                    xnbVar.N0.setTranslationY(f3);
                    xnbVar.N0.L = false;
                    xnbVar.p2 = null;
                    xnbVar.q2 = null;
                    break;
                }
                break;
        }
    }
}
