// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum r3c extends m4c {
    public r3c() {
        super("BeforeDoctypeName", 51);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        n1c n1cVar = w1cVar.m;
        boolean o = pl1Var.o();
        s3c s3cVar = m4c.q0;
        if (o) {
            n1cVar.s();
            w1cVar.c = s3cVar;
            return;
        }
        char d = pl1Var.d();
        if (d == 0) {
            w1cVar.m(this);
            n1cVar.s();
            n1cVar.e.append((char) 65533);
            w1cVar.c = s3cVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                w1cVar.l(this);
                n1cVar.s();
                w1cVar.j();
                w1cVar.c = m4c.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            n1cVar.s();
            n1cVar.e.append(d);
            w1cVar.c = s3cVar;
        }
    }
}
