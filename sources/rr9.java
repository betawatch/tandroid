// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class rr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ et8 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ rr9(et8 et8Var, Exception exc, byte b) {
        this.a = b;
        this.b = et8Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        et8 et8Var = this.b;
        switch (b) {
            case 0:
                ((bs9) et8Var.b).h(exc);
                break;
            default:
                bs9 bs9Var = (bs9) et8Var.b;
                bs9Var.m.a("recording segment interrupted in state=".concat(mk9.A(bs9Var.b0)), exc);
                int i = bs9Var.b0;
                if (i != 3) {
                    if (i == 2) {
                        bs9Var.E = true;
                        break;
                    }
                } else {
                    bs9Var.q();
                    break;
                }
                break;
        }
    }
}
