// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x49 b;

    public /* synthetic */ n49(x49 x49Var, byte b) {
        this.a = b;
        this.b = x49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x49 x49Var = this.b;
        switch (b) {
            case 0:
                x49Var.c();
                break;
            case 1:
                x49Var.d();
                break;
            case 2:
                x49Var.g(false);
                break;
            default:
                x49Var.e();
                break;
        }
    }
}
