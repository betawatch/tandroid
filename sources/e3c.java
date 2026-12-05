// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum e3c extends f4c {
    public e3c() {
        super("Comment", 46);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        f1c f1cVar = p1cVar.n;
        char i = jl1Var.i();
        if (i == 0) {
            p1cVar.m(this);
            jl1Var.a();
            f1cVar.e.append((char) 65533);
        } else if (i == '-') {
            p1cVar.a(f4c.l0);
        } else {
            if (i != 65535) {
                f1cVar.e.append(jl1Var.g('-', 0));
                return;
            }
            p1cVar.l(this);
            p1cVar.i();
            p1cVar.c = f4c.a;
        }
    }
}
