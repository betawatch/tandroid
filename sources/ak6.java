// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ak6 {
    public final xj6 a;
    public final bie b = new bie(0.0f);
    public final bie c = new bie(0.0f);
    public final bie d = new bie(0.0f);
    public final bie e = new bie(0.0f);
    public final bie f = new bie(0.0f);
    public final bie g = new bie(0.0f);

    public ak6(bk6 bk6Var, xj6 xj6Var) {
        this.a = xj6Var;
    }

    public final void a(int i, boolean z) {
        bie bieVar = this.c;
        bie bieVar2 = this.b;
        if (z) {
            bieVar2.c = i;
            bieVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            bieVar2.d(i);
            bieVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
