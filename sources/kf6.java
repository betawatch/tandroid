// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag6 b;
    public final /* synthetic */ xm5 c;

    public /* synthetic */ kf6(ag6 ag6Var, xm5 xm5Var, byte b) {
        this.a = b;
        this.b = ag6Var;
        this.c = xm5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ag6 ag6Var = this.b;
                xm5 xm5Var = this.c;
                if (ag6Var.H != null && ag6Var.getParentActivity() != null) {
                    try {
                        ((dn2) xm5Var).t();
                        ((r9f) a.j()).initializeMaps(a.b);
                        ((dn2) ag6Var.H).l(new fw(ag6Var, (byte) 9));
                        ag6Var.x0 = true;
                        if (ag6Var.y0) {
                            ((dn2) ag6Var.H).B();
                            break;
                        }
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                ag6 ag6Var2 = this.b;
                xm5 xm5Var2 = this.c;
                try {
                    ((dn2) xm5Var2).t();
                } catch (Exception unused) {
                }
                gl.d3(new kf6(ag6Var2, xm5Var2, (byte) 0));
                break;
        }
    }
}
