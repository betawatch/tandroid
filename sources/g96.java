// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class g96 {
    public final d96 a;
    public final ygc b = new ygc(0.0f);
    public final ygc c = new ygc(0.0f);
    public final ygc d = new ygc(0.0f);
    public final ygc e = new ygc(0.0f);
    public final ygc f = new ygc(0.0f);
    public final ygc g = new ygc(0.0f);

    public g96(h96 h96Var, d96 d96Var) {
        this.a = d96Var;
    }

    public final void a(int i, boolean z) {
        ygc ygcVar = this.c;
        ygc ygcVar2 = this.b;
        if (z) {
            ygcVar2.c = i;
            ygcVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            ygcVar2.d(i);
            ygcVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
