// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class st5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt5 b;

    public /* synthetic */ st5(vt5 vt5Var, byte b) {
        this.a = b;
        this.b = vt5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vt5 vt5Var = this.b;
        switch (b) {
            case 0:
                t11 t11Var = vt5Var.A;
                if (t11Var != null) {
                    vt5Var.a.g(t11Var);
                    vt5Var.A = null;
                    break;
                }
                break;
            default:
                vt5Var.a(null, true, null);
                break;
        }
    }
}
