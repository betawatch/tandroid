// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class m99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q99 b;

    public /* synthetic */ m99(q99 q99Var, byte b) {
        this.a = b;
        this.b = q99Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().y() != null && !this.b.a.getImageReceiver().y().l0 && !this.b.a.getImageReceiver().y().u()) {
                    this.b.a.getImageReceiver().y().start();
                }
                this.b.F = false;
                break;
            default:
                q99 q99Var = this.b;
                s99 s99Var = q99Var.Q;
                try {
                    q99Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                s99Var.n0 = s99Var.U.indexOf(q99Var.e);
                s99Var.m0 = q99Var.e;
                s99Var.invalidate();
                break;
        }
    }
}
