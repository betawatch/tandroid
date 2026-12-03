// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum p1c extends q2c {
    public p1c() {
        super("Comment", 46);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        qzb qzbVar = a0cVar.n;
        char i = jl1Var.i();
        if (i == 0) {
            a0cVar.m(this);
            jl1Var.a();
            qzbVar.e.append((char) 65533);
        } else if (i == '-') {
            a0cVar.a(q2c.l0);
        } else {
            if (i != 65535) {
                qzbVar.e.append(jl1Var.g('-', 0));
                return;
            }
            a0cVar.l(this);
            a0cVar.i();
            a0cVar.c = q2c.a;
        }
    }
}
