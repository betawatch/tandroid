// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg1 b;

    public /* synthetic */ og1(pg1 pg1Var, byte b) {
        this.a = b;
        this.b = pg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pg1 pg1Var = this.b;
        switch (b) {
            case 0:
                e61 e61Var = pg1Var.a;
                if (e61Var != null) {
                    e61Var.d.requestFocus();
                    cm.H3(pg1Var.a.d);
                    break;
                }
                break;
            default:
                pg1Var.g0();
                break;
        }
    }
}
