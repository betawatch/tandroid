// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum d4c extends f4c {
    public d4c() {
        super("TagOpen", 7);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i == '!') {
            p1cVar.a(f4c.h0);
            return;
        }
        if (i == '/') {
            p1cVar.a(f4c.n);
            return;
        }
        if (i == '?') {
            p1cVar.a(f4c.g0);
            return;
        }
        if (jl1Var.o()) {
            p1cVar.d(true);
            p1cVar.c = f4c.r;
        } else {
            p1cVar.m(this);
            p1cVar.f('<');
            p1cVar.c = f4c.a;
        }
    }
}
