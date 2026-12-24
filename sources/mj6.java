// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck6 b;
    public final /* synthetic */ uq5 c;

    public /* synthetic */ mj6(ck6 ck6Var, uq5 uq5Var, byte b) {
        this.a = b;
        this.b = ck6Var;
        this.c = uq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ck6 ck6Var = this.b;
                uq5 uq5Var = this.c;
                if (ck6Var.H != null && ck6Var.getParentActivity() != null) {
                    try {
                        ((ko2) uq5Var).w();
                        ((lif) a.j()).initializeMaps(a.b);
                        ((ko2) ck6Var.H).p(new dx(ck6Var, (byte) 9));
                        ck6Var.x0 = true;
                        if (ck6Var.y0) {
                            ((ko2) ck6Var.H).z();
                            break;
                        }
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                ck6 ck6Var2 = this.b;
                uq5 uq5Var2 = this.c;
                try {
                    ((ko2) uq5Var2).w();
                } catch (Exception unused) {
                }
                bm.g3(new mj6(ck6Var2, uq5Var2, (byte) 0));
                break;
        }
    }
}
