// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum n1c extends v1c {
    public n1c() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        wyb wybVar = fzbVar.m;
        char d = wk1Var.d();
        if (d == 0) {
            fzbVar.m(this);
            wybVar.g.append((char) 65533);
            return;
        }
        if (d == '\'') {
            fzbVar.c = v1c.C0;
            return;
        }
        qzb qzbVar = v1c.a;
        if (d == '>') {
            fzbVar.m(this);
            fzbVar.j();
            fzbVar.c = qzbVar;
        } else {
            if (d != 65535) {
                wybVar.g.append(d);
                return;
            }
            fzbVar.l(this);
            fzbVar.j();
            fzbVar.c = qzbVar;
        }
    }
}
