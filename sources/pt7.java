// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rt7 b;

    public /* synthetic */ pt7(rt7 rt7Var, byte b) {
        this.a = b;
        this.b = rt7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rt7 rt7Var = this.b;
        switch (b) {
            case 0:
                rt7Var.A();
                break;
            case 1:
                rt7Var.a();
                break;
            default:
                rt7Var.p(true);
                break;
        }
    }
}
