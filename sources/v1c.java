// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum v1c extends q2c {
    public v1c() {
        super("BeforeDoctypeName", 51);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        rzb rzbVar = a0cVar.m;
        boolean o = jl1Var.o();
        w1c w1cVar = q2c.q0;
        if (o) {
            rzbVar.s();
            a0cVar.c = w1cVar;
            return;
        }
        char d = jl1Var.d();
        if (d == 0) {
            a0cVar.m(this);
            rzbVar.s();
            rzbVar.e.append((char) 65533);
            a0cVar.c = w1cVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                a0cVar.l(this);
                rzbVar.s();
                a0cVar.j();
                a0cVar.c = q2c.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            rzbVar.s();
            rzbVar.e.append(d);
            a0cVar.c = w1cVar;
        }
    }
}
