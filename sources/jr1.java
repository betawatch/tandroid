// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e10 b;

    public /* synthetic */ jr1(e10 e10Var, byte b) {
        this.a = b;
        this.b = e10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e10 e10Var = this.b;
        switch (b) {
            case 0:
                an.J3(e10Var);
                break;
            default:
                tx8 tx8Var = (tx8) e10Var.j2;
                wf2 wf2Var = tx8Var.n;
                if (wf2Var != null && wf2Var.getDelegate() != null) {
                    tx8Var.n.getDelegate().l1(tx8Var.n, false);
                    break;
                }
                break;
        }
    }
}
