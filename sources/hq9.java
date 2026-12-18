// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq9 b;

    public /* synthetic */ hq9(nq9 nq9Var, byte b) {
        this.a = b;
        this.b = nq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nq9 nq9Var = this.b;
        switch (b) {
            case 0:
                mq9 mq9Var = nq9Var.a;
                if (mq9Var != null) {
                    mq9Var.E();
                    break;
                }
                break;
            case 1:
                nq9Var.c.a(nq9Var.r);
                lq9 lq9Var = nq9Var.d;
                lq9Var.getClass();
                lq9Var.postRunnable(new kq9(lq9Var, (byte) 1));
                nq9Var.d = null;
                break;
            default:
                nq9Var.c.q(nq9Var.y);
                break;
        }
    }
}
