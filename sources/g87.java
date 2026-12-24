// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p87 b;

    public /* synthetic */ g87(p87 p87Var, byte b) {
        this.a = b;
        this.b = p87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p87 p87Var = this.b;
        switch (b) {
            case 0:
                p87Var.e();
                break;
            case 1:
                p87.k(p87Var.q, true, true);
                break;
            default:
                p87Var.e();
                break;
        }
    }
}
