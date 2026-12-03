// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug6 b;
    public final /* synthetic */ rn5 c;

    public /* synthetic */ eg6(ug6 ug6Var, rn5 rn5Var, byte b) {
        this.a = b;
        this.b = ug6Var;
        this.c = rn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ug6 ug6Var = this.b;
                rn5 rn5Var = this.c;
                if (ug6Var.H != null && ug6Var.getParentActivity() != null) {
                    try {
                        ((rn2) rn5Var).w();
                        ((qaf) a.j()).initializeMaps(a.b);
                        ((rn2) ug6Var.H).p(new sw(ug6Var, (byte) 9));
                        ug6Var.x0 = true;
                        if (ug6Var.y0) {
                            ((rn2) ug6Var.H).A();
                            break;
                        }
                    } catch (Exception e) {
                        ue4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                ug6 ug6Var2 = this.b;
                rn5 rn5Var2 = this.c;
                try {
                    ((rn2) rn5Var2).w();
                } catch (Exception unused) {
                }
                ol.d3(new eg6(ug6Var2, rn5Var2, (byte) 0));
                break;
        }
    }
}
