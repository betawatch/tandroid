// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum e4c extends m4c {
    public e4c() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        n1c n1cVar = w1cVar.m;
        char d = pl1Var.d();
        if (d == 0) {
            w1cVar.m(this);
            n1cVar.g.append((char) 65533);
            return;
        }
        if (d == '\'') {
            w1cVar.c = m4c.C0;
            return;
        }
        h2c h2cVar = m4c.a;
        if (d == '>') {
            w1cVar.m(this);
            w1cVar.j();
            w1cVar.c = h2cVar;
        } else {
            if (d != 65535) {
                n1cVar.g.append(d);
                return;
            }
            w1cVar.l(this);
            w1cVar.j();
            w1cVar.c = h2cVar;
        }
    }
}
