// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc8 b;
    public final /* synthetic */ ty c;

    public /* synthetic */ qc8(sc8 sc8Var, ty tyVar, byte b) {
        this.a = b;
        this.b = sc8Var;
        this.c = tyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ty tyVar = this.c;
        sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                sc8Var.p(tyVar, true);
                break;
            default:
                sc8Var.f.f(new qc8(sc8Var, tyVar, (byte) 0));
                break;
        }
    }
}
