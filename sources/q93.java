// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q93 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w93 b;

    public /* synthetic */ q93(w93 w93Var, byte b) {
        this.a = b;
        this.b = w93Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w93 w93Var = this.b;
        switch (b) {
            case 0:
                w93Var.a.invalidate();
                break;
            default:
                qfa qfaVar = w93Var.c;
                if (qfaVar.getParent() != null) {
                    if (w93Var.d) {
                        an.F2(qfaVar);
                    } else {
                        try {
                            w93Var.b.removeView(qfaVar);
                        } catch (Exception unused) {
                        }
                    }
                    e89 e89Var = w93Var.q;
                    if (e89Var != null) {
                        e89Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
