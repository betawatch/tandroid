// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum h2c extends q2c {
    public h2c() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        rzb rzbVar = a0cVar.m;
        char d = jl1Var.d();
        if (d == 0) {
            a0cVar.m(this);
            rzbVar.g.append((char) 65533);
            return;
        }
        if (d == '\"') {
            a0cVar.c = q2c.C0;
            return;
        }
        l0c l0cVar = q2c.a;
        if (d == '>') {
            a0cVar.m(this);
            a0cVar.j();
            a0cVar.c = l0cVar;
        } else {
            if (d != 65535) {
                rzbVar.g.append(d);
                return;
            }
            a0cVar.l(this);
            a0cVar.j();
            a0cVar.c = l0cVar;
        }
    }
}
