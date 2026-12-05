// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum k3c extends f4c {
    public k3c() {
        super("BeforeDoctypeName", 51);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        g1c g1cVar = p1cVar.m;
        boolean o = jl1Var.o();
        l3c l3cVar = f4c.q0;
        if (o) {
            g1cVar.s();
            p1cVar.c = l3cVar;
            return;
        }
        char d = jl1Var.d();
        if (d == 0) {
            p1cVar.m(this);
            g1cVar.s();
            g1cVar.e.append((char) 65533);
            p1cVar.c = l3cVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                p1cVar.l(this);
                g1cVar.s();
                p1cVar.j();
                p1cVar.c = f4c.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            g1cVar.s();
            g1cVar.e.append(d);
            p1cVar.c = l3cVar;
        }
    }
}
