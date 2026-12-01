// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum u0c extends v1c {
    public u0c() {
        super("Comment", 46);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        vyb vybVar = fzbVar.n;
        char i = wk1Var.i();
        if (i == 0) {
            fzbVar.m(this);
            wk1Var.a();
            vybVar.e.append((char) 65533);
        } else if (i == '-') {
            fzbVar.a(v1c.l0);
        } else {
            if (i != 65535) {
                vybVar.e.append(wk1Var.g('-', 0));
                return;
            }
            fzbVar.l(this);
            fzbVar.i();
            fzbVar.c = v1c.a;
        }
    }
}
