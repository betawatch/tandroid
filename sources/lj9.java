// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj9 b;

    public /* synthetic */ lj9(rj9 rj9Var, byte b) {
        this.a = b;
        this.b = rj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rj9 rj9Var = this.b;
        switch (b) {
            case 0:
                qj9 qj9Var = rj9Var.a;
                if (qj9Var != null) {
                    qj9Var.u();
                    break;
                }
                break;
            case 1:
                rj9Var.c.a(rj9Var.r);
                pj9 pj9Var = rj9Var.d;
                pj9Var.getClass();
                pj9Var.postRunnable(new oj9(pj9Var, (byte) 1));
                rj9Var.d = null;
                break;
            default:
                rj9Var.c.q(rj9Var.y);
                break;
        }
    }
}
