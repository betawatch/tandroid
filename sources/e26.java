// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h26 b;

    public /* synthetic */ e26(h26 h26Var, byte b) {
        this.a = b;
        this.b = h26Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h26 h26Var = this.b;
        switch (b) {
            case 0:
                p31 p31Var = h26Var.A;
                if (p31Var != null) {
                    h26Var.a.g(p31Var);
                    h26Var.A = null;
                    break;
                }
                break;
            default:
                h26Var.a(null, true, null);
                break;
        }
    }
}
