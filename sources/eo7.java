// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ s67 d;

    public /* synthetic */ eo7(int i, s67 s67Var, qo7 qo7Var) {
        this.a = (byte) 2;
        this.b = qo7Var;
        this.d = s67Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        s67 s67Var = this.d;
        qo7 qo7Var = this.b;
        switch (b) {
            case 0:
                qo7Var.H0(i, s67Var, true);
                break;
            case 1:
                qo7Var.H0(i, s67Var, false);
                break;
            default:
                hm.g(qo7Var.A0(s67Var));
                d41.b0(qo7Var).k(false).j();
                qo7Var.D0(qo7Var.n0(i, s67Var, "forward", "copy_link"));
                break;
        }
    }

    public /* synthetic */ eo7(qo7 qo7Var, int i, s67 s67Var, byte b) {
        this.a = b;
        this.b = qo7Var;
        this.c = i;
        this.d = s67Var;
    }
}
