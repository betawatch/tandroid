// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bg6 b;
    public final /* synthetic */ ym5 c;

    public /* synthetic */ lf6(bg6 bg6Var, ym5 ym5Var, byte b) {
        this.a = b;
        this.b = bg6Var;
        this.c = ym5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bg6 bg6Var = this.b;
                ym5 ym5Var = this.c;
                if (bg6Var.H != null && bg6Var.getParentActivity() != null) {
                    try {
                        ((dn2) ym5Var).t();
                        ((q9f) a.j()).initializeMaps(a.b);
                        ((dn2) bg6Var.H).l(new fw(bg6Var, (byte) 9));
                        bg6Var.x0 = true;
                        if (bg6Var.y0) {
                            ((dn2) bg6Var.H).B();
                            break;
                        }
                    } catch (Exception e) {
                        ae4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                bg6 bg6Var2 = this.b;
                ym5 ym5Var2 = this.c;
                try {
                    ((dn2) ym5Var2).t();
                } catch (Exception unused) {
                }
                gl.d3(new lf6(bg6Var2, ym5Var2, (byte) 0));
                break;
        }
    }
}
