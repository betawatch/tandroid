// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum t0c extends v1c {
    public t0c() {
        super("CommentStartDash", 45);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        vyb vybVar = fzbVar.n;
        char d = wk1Var.d();
        u0c u0cVar = v1c.k0;
        if (d == 0) {
            fzbVar.m(this);
            vybVar.e.append((char) 65533);
            fzbVar.c = u0cVar;
            return;
        }
        if (d == '-') {
            fzbVar.c = v1c.j0;
            return;
        }
        qzb qzbVar = v1c.a;
        if (d == '>') {
            fzbVar.m(this);
            fzbVar.i();
            fzbVar.c = qzbVar;
        } else if (d != 65535) {
            vybVar.e.append(d);
            fzbVar.c = u0cVar;
        } else {
            fzbVar.l(this);
            fzbVar.i();
            fzbVar.c = qzbVar;
        }
    }
}
