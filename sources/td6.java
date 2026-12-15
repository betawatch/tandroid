// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class td6 {
    public final qd6 a;
    public final nnc b = new nnc(0.0f);
    public final nnc c = new nnc(0.0f);
    public final nnc d = new nnc(0.0f);
    public final nnc e = new nnc(0.0f);
    public final nnc f = new nnc(0.0f);
    public final nnc g = new nnc(0.0f);

    public td6(ud6 ud6Var, qd6 qd6Var) {
        this.a = qd6Var;
    }

    public final void a(int i, boolean z) {
        nnc nncVar = this.c;
        nnc nncVar2 = this.b;
        if (z) {
            nncVar2.c = i;
            nncVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            nncVar2.d(i);
            nncVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
