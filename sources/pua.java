// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tva b;

    public /* synthetic */ pua(tva tvaVar, byte b) {
        this.a = b;
        this.b = tvaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tva tvaVar = this.b;
        switch (b) {
            case 0:
                tvaVar.u2 = true;
                ky4 ky4Var = tvaVar.s2;
                ky4Var.r.setText("");
                cm.H3(ky4Var.r);
                break;
            default:
                us6 us6Var = new us6((byte) 24);
                if (!tvaVar.d) {
                    us6Var.run();
                    break;
                } else {
                    ky4 ky4Var2 = tvaVar.s2;
                    if (ky4Var2 != null) {
                        cm.w1(ky4Var2.r);
                    }
                    cm.g3(us6Var, 300L);
                    break;
                }
        }
    }
}
