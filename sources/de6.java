// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class de6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe6 b;
    public final /* synthetic */ il5 c;

    public /* synthetic */ de6(qe6 qe6Var, il5 il5Var, byte b) {
        this.a = b;
        this.b = qe6Var;
        this.c = il5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qe6 qe6Var = this.b;
                il5 il5Var = this.c;
                if (qe6Var.K != null && qe6Var.getParentActivity() != null) {
                    try {
                        ((ll2) il5Var).A();
                        ((qii) a.j()).initializeMaps(a.b);
                        ((ll2) qe6Var.K).q(new lx(qe6Var, (byte) 9));
                        qe6Var.A0 = true;
                        if (qe6Var.B0) {
                            ((ll2) qe6Var.K).E();
                            break;
                        }
                    } catch (Exception e) {
                        xc4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                qe6 qe6Var2 = this.b;
                il5 il5Var2 = this.c;
                try {
                    ((ll2) il5Var2).A();
                } catch (Exception unused) {
                }
                pm.h3(new de6(qe6Var2, il5Var2, (byte) 0));
                break;
        }
    }
}
