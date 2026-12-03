// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public enum v1c extends q2c {
    public v1c() {
        super("BeforeDoctypeName", 51);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        qzb qzbVar = a0cVar.m;
        boolean o = kl1Var.o();
        w1c w1cVar = q2c.q0;
        if (o) {
            qzbVar.s();
            a0cVar.c = w1cVar;
            return;
        }
        char d = kl1Var.d();
        if (d == 0) {
            a0cVar.m(this);
            qzbVar.s();
            qzbVar.e.append((char) 65533);
            a0cVar.c = w1cVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                a0cVar.l(this);
                qzbVar.s();
                a0cVar.j();
                a0cVar.c = q2c.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            qzbVar.s();
            qzbVar.e.append(d);
            a0cVar.c = w1cVar;
        }
    }
}
