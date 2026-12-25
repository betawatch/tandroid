// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bq6 b;
    public final /* synthetic */ ew5 c;

    public /* synthetic */ lp6(bq6 bq6Var, ew5 ew5Var, byte b) {
        this.a = b;
        this.b = bq6Var;
        this.c = ew5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bq6 bq6Var = this.b;
                ew5 ew5Var = this.c;
                if (bq6Var.K != null && bq6Var.getParentActivity() != null) {
                    try {
                        ((pq2) ew5Var).x();
                        ((jxe) a.j()).initializeMaps(a.b);
                        ((pq2) bq6Var.K).m(new gy(bq6Var, (byte) 9));
                        bq6Var.A0 = true;
                        if (bq6Var.B0) {
                            ((pq2) bq6Var.K).B();
                            break;
                        }
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                bq6 bq6Var2 = this.b;
                ew5 ew5Var2 = this.c;
                try {
                    ((pq2) ew5Var2).x();
                } catch (Exception unused) {
                }
                cn.g3(new lp6(bq6Var2, ew5Var2, (byte) 0));
                break;
        }
    }
}
