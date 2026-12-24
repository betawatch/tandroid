// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej4 b;

    public /* synthetic */ dj4(ej4 ej4Var, byte b) {
        this.a = b;
        this.b = ej4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ej4 ej4Var = this.b;
        switch (b) {
            case 0:
                ej4Var.d();
                break;
            case 1:
                ej4Var.a();
                break;
            default:
                ej4Var.b(ej4Var.E);
                break;
        }
    }
}
