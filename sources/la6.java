// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class la6 {
    public final ia6 a;
    public final jkf b = new jkf(0.0f);
    public final jkf c = new jkf(0.0f);
    public final jkf d = new jkf(0.0f);
    public final jkf e = new jkf(0.0f);
    public final jkf f = new jkf(0.0f);
    public final jkf g = new jkf(0.0f);

    public la6(ma6 ma6Var, ia6 ia6Var) {
        this.a = ia6Var;
    }

    public final void a(int i, boolean z) {
        jkf jkfVar = this.c;
        jkf jkfVar2 = this.b;
        if (z) {
            jkfVar2.c = i;
            jkfVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            jkfVar2.d(i);
            jkfVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
