// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oe6 implements pe6 {
    public final /* synthetic */ qe6 a;
    public final /* synthetic */ se6 b;

    public oe6(qe6 qe6Var, se6 se6Var) {
        this.a = qe6Var;
        this.b = se6Var;
    }

    @Override // pe6
    public final void a(String str) {
        qe6 qe6Var = this.a;
        if (str != null) {
            qe6Var.a(str, true);
            return;
        }
        qe6Var.n = true;
        if (qe6Var.r) {
            pm.r(qe6Var);
        }
        qe6Var.r = false;
        this.b.b(null);
    }

    @Override // pe6
    public final void b(String str) {
        this.a.a(str, false);
    }
}
