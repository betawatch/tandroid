// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tb1 b;

    public /* synthetic */ rb1(tb1 tb1Var, byte b) {
        this.a = b;
        this.b = tb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tb1 tb1Var = this.b;
        switch (b) {
            case 0:
                tb1Var.x = false;
                tb1Var.c();
                break;
            default:
                tb1Var.a.setVisibility(4);
                break;
        }
    }
}
