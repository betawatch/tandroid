// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vp6 b;
    public final /* synthetic */ xv5 c;

    public /* synthetic */ fp6(vp6 vp6Var, xv5 xv5Var, byte b) {
        this.a = b;
        this.b = vp6Var;
        this.c = xv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                vp6 vp6Var = this.b;
                xv5 xv5Var = this.c;
                if (vp6Var.K != null && vp6Var.getParentActivity() != null) {
                    try {
                        ((iq2) xv5Var).t();
                        ((jgg) a.j()).initializeMaps(a.b);
                        ((iq2) vp6Var.K).l(new ey(vp6Var, (byte) 9));
                        vp6Var.A0 = true;
                        if (vp6Var.B0) {
                            ((iq2) vp6Var.K).z();
                            break;
                        }
                    } catch (Exception e) {
                        lk4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                vp6 vp6Var2 = this.b;
                xv5 xv5Var2 = this.c;
                try {
                    ((iq2) xv5Var2).t();
                } catch (Exception unused) {
                }
                an.h3(new fp6(vp6Var2, xv5Var2, (byte) 0));
                break;
        }
    }
}
