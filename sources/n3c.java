// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum n3c extends m4c {
    public n3c() {
        super("CommentEnd", 48);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        m1c m1cVar = w1cVar.n;
        char d = pl1Var.d();
        l3c l3cVar = m4c.k0;
        if (d == 0) {
            w1cVar.m(this);
            StringBuilder sb = m1cVar.e;
            sb.append("--");
            sb.append((char) 65533);
            w1cVar.c = l3cVar;
            return;
        }
        if (d == '!') {
            w1cVar.m(this);
            w1cVar.c = m4c.n0;
            return;
        }
        if (d == '-') {
            w1cVar.m(this);
            m1cVar.e.append('-');
            return;
        }
        h2c h2cVar = m4c.a;
        if (d == '>') {
            w1cVar.i();
            w1cVar.c = h2cVar;
        } else if (d == 65535) {
            w1cVar.l(this);
            w1cVar.i();
            w1cVar.c = h2cVar;
        } else {
            w1cVar.m(this);
            StringBuilder sb2 = m1cVar.e;
            sb2.append("--");
            sb2.append(d);
            w1cVar.c = l3cVar;
        }
    }
}
