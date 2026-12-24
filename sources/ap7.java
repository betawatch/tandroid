// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ap7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp7 b;

    public /* synthetic */ ap7(cp7 cp7Var, byte b) {
        this.a = b;
        this.b = cp7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cp7 cp7Var = this.b;
        switch (b) {
            case 0:
                cp7Var.A();
                break;
            case 1:
                cp7Var.a();
                break;
            default:
                cp7Var.p(true);
                break;
        }
    }
}
