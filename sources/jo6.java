// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh3 b;

    public /* synthetic */ jo6(zh3 zh3Var, byte b) {
        this.a = b;
        this.b = zh3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zh3 zh3Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new jo6(zh3Var, (byte) 1));
                break;
            default:
                zh3Var.a("CANCELLED");
                break;
        }
    }
}
