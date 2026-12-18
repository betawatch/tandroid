// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cs4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs4 b;
    public final /* synthetic */ nx9 c;

    public /* synthetic */ cs4(hs4 hs4Var, nx9 nx9Var, byte b) {
        this.a = b;
        this.b = hs4Var;
        this.c = nx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nx9 nx9Var = this.c;
        hs4 hs4Var = this.b;
        hs4Var.getClass();
        switch (b) {
            case 0:
                cm.g3(new cs4(hs4Var, nx9Var, (byte) 1), 320L);
                break;
            default:
                nx9Var.a(new gp3(hs4Var, (byte) 9));
                break;
        }
    }
}
