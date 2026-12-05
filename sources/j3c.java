// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum j3c extends f4c {
    public j3c() {
        super("Doctype", 50);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        k3c k3cVar = f4c.p0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            p1cVar.c = k3cVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                p1cVar.m(this);
                p1cVar.c = k3cVar;
                return;
            }
            p1cVar.l(this);
        }
        p1cVar.m(this);
        p1cVar.m.s();
        p1cVar.j();
        p1cVar.c = f4c.a;
    }
}
