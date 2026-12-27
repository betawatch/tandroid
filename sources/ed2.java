// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd2 b;

    public /* synthetic */ ed2(qd2 qd2Var, byte b) {
        this.a = b;
        this.b = qd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qd2 qd2Var = this.b;
        switch (b) {
            case 0:
                qd2Var.g0 = true;
                qd2Var.q0();
                break;
            case 1:
                qd2Var.b0 = qd2Var.getMessagesController().O0(Long.valueOf(qd2Var.d0));
                qd2Var.n0();
                break;
            case 2:
                qd2Var.p0(false);
                break;
            case 3:
                qd2Var.g0 = true;
                if (qd2Var.b.length() > 0) {
                    qd2Var.k0(qd2Var.b.getText().toString());
                }
                qd2Var.q0();
                break;
            case 4:
                qd2Var.n0();
                break;
            default:
                qd2Var.p0(true);
                break;
        }
    }
}
