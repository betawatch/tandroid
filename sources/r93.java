// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r93 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x93 b;

    public /* synthetic */ r93(x93 x93Var, byte b) {
        this.a = b;
        this.b = x93Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x93 x93Var = this.b;
        switch (b) {
            case 0:
                x93Var.a.invalidate();
                break;
            default:
                pga pgaVar = x93Var.c;
                if (pgaVar.getParent() != null) {
                    if (x93Var.d) {
                        an.F2(pgaVar);
                    } else {
                        try {
                            x93Var.b.removeView(pgaVar);
                        } catch (Exception unused) {
                        }
                    }
                    d99 d99Var = x93Var.q;
                    if (d99Var != null) {
                        d99Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
