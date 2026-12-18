// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ct6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gp3 b;

    public /* synthetic */ ct6(gp3 gp3Var, byte b) {
        this.a = b;
        this.b = gp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gp3 gp3Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new ct6(gp3Var, (byte) 1));
                break;
            default:
                gp3Var.a("CANCELLED");
                break;
        }
    }
}
