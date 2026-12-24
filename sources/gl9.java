// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ml9 b;

    public /* synthetic */ gl9(ml9 ml9Var, byte b) {
        this.a = b;
        this.b = ml9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ml9 ml9Var = this.b;
        switch (b) {
            case 0:
                ll9 ll9Var = ml9Var.a;
                if (ll9Var != null) {
                    ll9Var.z();
                    break;
                }
                break;
            case 1:
                ml9Var.c.a(ml9Var.r);
                kl9 kl9Var = ml9Var.d;
                kl9Var.getClass();
                kl9Var.postRunnable(new jl9(kl9Var, (byte) 1));
                ml9Var.d = null;
                break;
            default:
                ml9Var.c.q(ml9Var.y);
                break;
        }
    }
}
