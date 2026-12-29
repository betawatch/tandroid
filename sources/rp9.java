// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class rp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp9 b;

    public /* synthetic */ rp9(wp9 wp9Var, byte b) {
        this.a = b;
        this.b = wp9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wp9 wp9Var = this.b;
        switch (b) {
            case 0:
                ts9 ts9Var = wp9Var.P2;
                if (ts9Var != null && wp9Var.j2 != null) {
                    wp9Var.Q2 = true;
                    ts9Var.b().a.m(false);
                    try {
                        wp9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((gr9) wp9Var.j2).a(wp9Var, wp9Var.P2, true);
                    break;
                }
                break;
            case 1:
                wp9Var.L();
                break;
            default:
                wp9Var.Q();
                break;
        }
    }
}
