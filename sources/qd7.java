// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fe7 b;

    public /* synthetic */ qd7(fe7 fe7Var, byte b) {
        this.a = b;
        this.b = fe7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        fe7 fe7Var = this.b;
        switch (b) {
            case 0:
                fe7Var.l();
                break;
            case 1:
                fe7Var.getClass();
                c1b.f(false);
                c1b c1bVar = fe7Var.i0;
                if (c1bVar != null) {
                    c1bVar.b(fe7Var.F);
                }
                bm.g3(new qd7(fe7Var, b2));
                break;
            case 2:
                c1b.f(false);
                c1b c1bVar2 = fe7Var.i0;
                if (c1bVar2 != null) {
                    c1bVar2.b(fe7Var.F);
                }
                bm.g3(new qd7(fe7Var, (byte) 3));
                break;
            default:
                fe7Var.k();
                break;
        }
    }
}
