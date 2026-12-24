// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class mu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su4 b;

    public /* synthetic */ mu4(su4 su4Var, byte b) {
        this.a = b;
        this.b = su4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        su4 su4Var = this.b;
        switch (b) {
            case 0:
                su4Var.t();
                if (su4Var.b.g()) {
                    cn.h3(this, 500L);
                    break;
                }
                break;
            default:
                if (!su4Var.b.B()) {
                    su4Var.y = false;
                    su4Var.q(false);
                    su4Var.A = false;
                    break;
                } else {
                    cn.h3(this, 1500L);
                    break;
                }
        }
    }
}
