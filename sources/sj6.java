// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ sj6(ak6 ak6Var, int i, byte b) {
        this.a = b;
        this.b = ak6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ak6 ak6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new sj6(ak6Var, i, (byte) 1));
                break;
            case 1:
                ak6Var.z(i);
                break;
            default:
                ak6Var.f.f[i].D(1.0f);
                break;
        }
    }
}
