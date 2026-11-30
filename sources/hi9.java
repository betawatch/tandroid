// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi9 b;

    public /* synthetic */ hi9(mi9 mi9Var, byte b) {
        this.a = b;
        this.b = mi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mi9 mi9Var = this.b;
        switch (b) {
            case 0:
                ll9 ll9Var = mi9Var.M2;
                if (ll9Var != null && mi9Var.g2 != null) {
                    mi9Var.N2 = true;
                    ll9Var.b().a.m(false);
                    try {
                        mi9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((wj9) mi9Var.g2).a(mi9Var, mi9Var.M2, true);
                    break;
                }
                break;
            case 1:
                mi9Var.K();
                break;
            default:
                mi9Var.P();
                break;
        }
    }
}
