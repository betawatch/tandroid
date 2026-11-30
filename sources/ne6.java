// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ne6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df6 b;
    public final /* synthetic */ am5 c;

    public /* synthetic */ ne6(df6 df6Var, am5 am5Var, byte b) {
        this.a = b;
        this.b = df6Var;
        this.c = am5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                df6 df6Var = this.b;
                am5 am5Var = this.c;
                if (df6Var.H != null && df6Var.getParentActivity() != null) {
                    try {
                        ((km2) am5Var).w();
                        ((o8f) a.j()).initializeMaps(a.b);
                        ((km2) df6Var.H).n(new gw(df6Var, (byte) 9));
                        df6Var.x0 = true;
                        if (df6Var.y0) {
                            ((km2) df6Var.H).A();
                            break;
                        }
                    } catch (Exception e) {
                        ed4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                df6 df6Var2 = this.b;
                am5 am5Var2 = this.c;
                try {
                    ((km2) am5Var2).w();
                } catch (Exception unused) {
                }
                hl.d3(new ne6(df6Var2, am5Var2, (byte) 0));
                break;
        }
    }
}
