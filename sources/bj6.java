// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj6 b;
    public final /* synthetic */ kq5 c;

    public /* synthetic */ bj6(qj6 qj6Var, kq5 kq5Var, byte b) {
        this.a = b;
        this.b = qj6Var;
        this.c = kq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qj6 qj6Var = this.b;
                kq5 kq5Var = this.c;
                if (qj6Var.K != null && qj6Var.getParentActivity() != null) {
                    try {
                        ((un2) kq5Var).z();
                        ((q7i) a.j()).initializeMaps(a.b);
                        ((un2) qj6Var.K).r(new px(qj6Var, (byte) 9));
                        qj6Var.A0 = true;
                        if (qj6Var.B0) {
                            ((un2) qj6Var.K).D();
                            break;
                        }
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                qj6 qj6Var2 = this.b;
                kq5 kq5Var2 = this.c;
                try {
                    ((un2) kq5Var2).z();
                } catch (Exception unused) {
                }
                nm.h3(new bj6(qj6Var2, kq5Var2, (byte) 0));
                break;
        }
    }
}
