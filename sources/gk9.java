// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk9 b;

    public /* synthetic */ gk9(mk9 mk9Var, byte b) {
        this.a = b;
        this.b = mk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mk9 mk9Var = this.b;
        switch (b) {
            case 0:
                lk9 lk9Var = mk9Var.a;
                if (lk9Var != null) {
                    lk9Var.D();
                    break;
                }
                break;
            case 1:
                mk9Var.c.a(mk9Var.r);
                kk9 kk9Var = mk9Var.d;
                kk9Var.getClass();
                kk9Var.postRunnable(new jk9(kk9Var, (byte) 1));
                mk9Var.d = null;
                break;
            default:
                mk9Var.c.q(mk9Var.y);
                break;
        }
    }
}
