// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum q3c extends f4c {
    public q3c() {
        super("DoctypePublicIdentifier_singleQuoted", 57);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        g1c g1cVar = p1cVar.m;
        char d = jl1Var.d();
        if (d == 0) {
            p1cVar.m(this);
            g1cVar.f.append((char) 65533);
            return;
        }
        if (d == '\'') {
            p1cVar.c = f4c.w0;
            return;
        }
        a2c a2cVar = f4c.a;
        if (d == '>') {
            p1cVar.m(this);
            p1cVar.j();
            p1cVar.c = a2cVar;
        } else {
            if (d != 65535) {
                g1cVar.f.append(d);
                return;
            }
            p1cVar.l(this);
            p1cVar.j();
            p1cVar.c = a2cVar;
        }
    }
}
