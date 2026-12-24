// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q52 implements lz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q52(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // lz3
    public final void a(g9b g9bVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                t52 t52Var = (t52) obj;
                t52Var.w = null;
                if (!z) {
                    t52Var.f = f3;
                    t52Var.c();
                    break;
                } else {
                    t52Var.h = f3;
                    break;
                }
            case 1:
                e9a e9aVar = (e9a) obj;
                f9a f9aVar = e9aVar.S;
                if (f9aVar.o0 == g9bVar) {
                    f9aVar.o0 = null;
                    if (!z) {
                        e9aVar.k(f3);
                        break;
                    }
                }
                break;
            default:
                svb svbVar = (svb) obj;
                if (!z) {
                    svbVar.Q0.setTranslationY(f3);
                    svbVar.Q0.O = false;
                    svbVar.s2 = null;
                    svbVar.t2 = null;
                    break;
                }
                break;
        }
    }
}
