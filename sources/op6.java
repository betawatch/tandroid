// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq6 b;
    public final /* synthetic */ iw5 c;

    public /* synthetic */ op6(eq6 eq6Var, iw5 iw5Var, byte b) {
        this.a = b;
        this.b = eq6Var;
        this.c = iw5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                eq6 eq6Var = this.b;
                iw5 iw5Var = this.c;
                if (eq6Var.K != null && eq6Var.getParentActivity() != null) {
                    try {
                        ((rq2) iw5Var).x();
                        ((sye) a.j()).initializeMaps(a.b);
                        ((rq2) eq6Var.K).m(new gy(eq6Var, (byte) 9));
                        eq6Var.A0 = true;
                        if (eq6Var.B0) {
                            ((rq2) eq6Var.K).B();
                            break;
                        }
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                eq6 eq6Var2 = this.b;
                iw5 iw5Var2 = this.c;
                try {
                    ((rq2) iw5Var2).x();
                } catch (Exception unused) {
                }
                cn.g3(new op6(eq6Var2, iw5Var2, (byte) 0));
                break;
        }
    }
}
