// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum g3c extends f4c {
    public g3c() {
        super("CommentEnd", 48);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        f1c f1cVar = p1cVar.n;
        char d = jl1Var.d();
        e3c e3cVar = f4c.k0;
        if (d == 0) {
            p1cVar.m(this);
            StringBuilder sb = f1cVar.e;
            sb.append("--");
            sb.append((char) 65533);
            p1cVar.c = e3cVar;
            return;
        }
        if (d == '!') {
            p1cVar.m(this);
            p1cVar.c = f4c.n0;
            return;
        }
        if (d == '-') {
            p1cVar.m(this);
            f1cVar.e.append('-');
            return;
        }
        a2c a2cVar = f4c.a;
        if (d == '>') {
            p1cVar.i();
            p1cVar.c = a2cVar;
        } else if (d == 65535) {
            p1cVar.l(this);
            p1cVar.i();
            p1cVar.c = a2cVar;
        } else {
            p1cVar.m(this);
            StringBuilder sb2 = f1cVar.e;
            sb2.append("--");
            sb2.append(d);
            p1cVar.c = e3cVar;
        }
    }
}
