// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum t1c extends q2c {
    public t1c() {
        super("CommentEndBang", 49);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        qzb qzbVar = a0cVar.n;
        char d = jl1Var.d();
        p1c p1cVar = q2c.k0;
        if (d == 0) {
            a0cVar.m(this);
            StringBuilder sb = qzbVar.e;
            sb.append("--!");
            sb.append((char) 65533);
            a0cVar.c = p1cVar;
            return;
        }
        if (d == '-') {
            qzbVar.e.append("--!");
            a0cVar.c = q2c.l0;
            return;
        }
        l0c l0cVar = q2c.a;
        if (d == '>') {
            a0cVar.i();
            a0cVar.c = l0cVar;
        } else if (d == 65535) {
            a0cVar.l(this);
            a0cVar.i();
            a0cVar.c = l0cVar;
        } else {
            StringBuilder sb2 = qzbVar.e;
            sb2.append("--!");
            sb2.append(d);
            a0cVar.c = p1cVar;
        }
    }
}
