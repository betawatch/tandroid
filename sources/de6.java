// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class de6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te6 b;
    public final /* synthetic */ rl5 c;

    public /* synthetic */ de6(te6 te6Var, rl5 rl5Var, byte b) {
        this.a = b;
        this.b = te6Var;
        this.c = rl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                te6 te6Var = this.b;
                rl5 rl5Var = this.c;
                if (te6Var.H != null && te6Var.getParentActivity() != null) {
                    try {
                        ((hn2) rl5Var).w();
                        ((i7f) a.j()).initializeMaps(a.b);
                        ((hn2) te6Var.H).n(new gx(te6Var, (byte) 9));
                        te6Var.x0 = true;
                        if (te6Var.y0) {
                            ((hn2) te6Var.H).A();
                            break;
                        }
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                te6 te6Var2 = this.b;
                rl5 rl5Var2 = this.c;
                try {
                    ((hn2) rl5Var2).w();
                } catch (Exception unused) {
                }
                hm.c3(new de6(te6Var2, rl5Var2, (byte) 0));
                break;
        }
    }
}
