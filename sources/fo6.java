// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo6 b;
    public final /* synthetic */ bv5 c;

    public /* synthetic */ fo6(vo6 vo6Var, bv5 bv5Var, byte b) {
        this.a = b;
        this.b = vo6Var;
        this.c = bv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                vo6 vo6Var = this.b;
                bv5 bv5Var = this.c;
                if (vo6Var.K != null && vo6Var.getParentActivity() != null) {
                    try {
                        ((pp2) bv5Var).x();
                        ((ewe) a.j()).initializeMaps(a.b);
                        ((pp2) vo6Var.K).p(new fx(vo6Var, (byte) 9));
                        vo6Var.A0 = true;
                        if (vo6Var.B0) {
                            ((pp2) vo6Var.K).B();
                            break;
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                vo6 vo6Var2 = this.b;
                bv5 bv5Var2 = this.c;
                try {
                    ((pp2) bv5Var2).x();
                } catch (Exception unused) {
                }
                cm.f3(new fo6(vo6Var2, bv5Var2, (byte) 0));
                break;
        }
    }
}
