// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum s3c extends m4c {
    public s3c() {
        super("DoctypeName", 52);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        n1c n1cVar = w1cVar.m;
        if (pl1Var.o()) {
            n1cVar.e.append(pl1Var.e());
            return;
        }
        char d = pl1Var.d();
        if (d == 0) {
            w1cVar.m(this);
            n1cVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            h2c h2cVar = m4c.a;
            if (d == '>') {
                w1cVar.j();
                w1cVar.c = h2cVar;
                return;
            } else if (d == 65535) {
                w1cVar.l(this);
                w1cVar.j();
                w1cVar.c = h2cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                n1cVar.e.append(d);
                return;
            }
        }
        w1cVar.c = m4c.r0;
    }
}
