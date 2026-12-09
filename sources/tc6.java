// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tc6 {
    public final qc6 a;
    public final rlc b = new rlc(0.0f);
    public final rlc c = new rlc(0.0f);
    public final rlc d = new rlc(0.0f);
    public final rlc e = new rlc(0.0f);
    public final rlc f = new rlc(0.0f);
    public final rlc g = new rlc(0.0f);

    public tc6(uc6 uc6Var, qc6 qc6Var) {
        this.a = qc6Var;
    }

    public final void a(int i, boolean z) {
        rlc rlcVar = this.c;
        rlc rlcVar2 = this.b;
        if (z) {
            rlcVar2.c = i;
            rlcVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            rlcVar2.d(i);
            rlcVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
