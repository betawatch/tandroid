// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj6 b;
    public final /* synthetic */ jq5 c;

    public /* synthetic */ aj6(qj6 qj6Var, jq5 jq5Var, byte b) {
        this.a = b;
        this.b = qj6Var;
        this.c = jq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qj6 qj6Var = this.b;
                jq5 jq5Var = this.c;
                if (qj6Var.H != null && qj6Var.getParentActivity() != null) {
                    try {
                        ((mo2) jq5Var).x();
                        ((cff) a.j()).initializeMaps(a.b);
                        ((mo2) qj6Var.H).p(new dx(qj6Var, (byte) 9));
                        qj6Var.x0 = true;
                        if (qj6Var.y0) {
                            ((mo2) qj6Var.H).B();
                            break;
                        }
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                qj6 qj6Var2 = this.b;
                jq5 jq5Var2 = this.c;
                try {
                    ((mo2) jq5Var2).x();
                } catch (Exception unused) {
                }
                bm.f3(new aj6(qj6Var2, jq5Var2, (byte) 0));
                break;
        }
    }
}
