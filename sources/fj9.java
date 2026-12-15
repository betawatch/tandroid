// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj9 b;

    public /* synthetic */ fj9(lj9 lj9Var, byte b) {
        this.a = b;
        this.b = lj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lj9 lj9Var = this.b;
        switch (b) {
            case 0:
                kj9 kj9Var = lj9Var.a;
                if (kj9Var != null) {
                    kj9Var.u();
                    break;
                }
                break;
            case 1:
                lj9Var.c.a(lj9Var.r);
                jj9 jj9Var = lj9Var.d;
                jj9Var.getClass();
                jj9Var.postRunnable(new ij9(jj9Var, (byte) 1));
                lj9Var.d = null;
                break;
            default:
                lj9Var.c.q(lj9Var.y);
                break;
        }
    }
}
