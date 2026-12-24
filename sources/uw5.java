// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xw5 b;

    public /* synthetic */ uw5(xw5 xw5Var, byte b) {
        this.a = b;
        this.b = xw5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xw5 xw5Var = this.b;
        switch (b) {
            case 0:
                b21 b21Var = xw5Var.A;
                if (b21Var != null) {
                    xw5Var.a.g(b21Var);
                    xw5Var.A = null;
                    break;
                }
                break;
            default:
                xw5Var.a(null, true, null);
                break;
        }
    }
}
