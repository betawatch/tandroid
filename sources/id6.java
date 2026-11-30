// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class id6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd6 b;
    public final /* synthetic */ wk5 c;

    public /* synthetic */ id6(yd6 yd6Var, wk5 wk5Var, byte b) {
        this.a = b;
        this.b = yd6Var;
        this.c = wk5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yd6 yd6Var = this.b;
                wk5 wk5Var = this.c;
                if (yd6Var.H != null && yd6Var.getParentActivity() != null) {
                    try {
                        ((jm2) wk5Var).y();
                        ((w6f) a.j()).initializeMaps(a.b);
                        ((jm2) yd6Var.H).n(new gw(yd6Var, (byte) 9));
                        yd6Var.x0 = true;
                        if (yd6Var.y0) {
                            ((jm2) yd6Var.H).B();
                            break;
                        }
                    } catch (Exception e) {
                        yc4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                yd6 yd6Var2 = this.b;
                wk5 wk5Var2 = this.c;
                try {
                    ((jm2) wk5Var2).y();
                } catch (Exception unused) {
                }
                gl.d3(new id6(yd6Var2, wk5Var2, (byte) 0));
                break;
        }
    }
}
