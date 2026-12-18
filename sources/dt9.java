// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class dt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht9 b;

    public /* synthetic */ dt9(ht9 ht9Var, byte b) {
        this.a = b;
        this.b = ht9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ht9 ht9Var = this.b;
        switch (b) {
            case 0:
                ht9Var.T0();
                break;
            default:
                ht9Var.g2.O(true);
                cm.g3(new dt9(ht9Var, (byte) 0), 150L);
                break;
        }
    }
}
