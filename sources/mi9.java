// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si9 b;

    public /* synthetic */ mi9(si9 si9Var, byte b) {
        this.a = b;
        this.b = si9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        si9 si9Var = this.b;
        switch (b) {
            case 0:
                ri9 ri9Var = si9Var.a;
                if (ri9Var != null) {
                    ri9Var.t();
                    break;
                }
                break;
            case 1:
                si9Var.c.a(si9Var.r);
                qi9 qi9Var = si9Var.d;
                qi9Var.getClass();
                qi9Var.postRunnable(new pi9(qi9Var, (byte) 1));
                si9Var.d = null;
                break;
            default:
                si9Var.c.q(si9Var.y);
                break;
        }
    }
}
