// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp0 b;

    public /* synthetic */ dp0(sp0 sp0Var, byte b) {
        this.a = b;
        this.b = sp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                sp0Var.a(null);
                break;
            default:
                cm.f3(new dp0(sp0Var, (byte) 0));
                break;
        }
    }
}
