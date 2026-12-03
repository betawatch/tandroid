// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public enum q1c extends q2c {
    public q1c() {
        super("CommentEndDash", 47);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        pzb pzbVar = a0cVar.n;
        char d = kl1Var.d();
        p1c p1cVar = q2c.k0;
        if (d == 0) {
            a0cVar.m(this);
            StringBuilder sb = pzbVar.e;
            sb.append('-');
            sb.append((char) 65533);
            a0cVar.c = p1cVar;
            return;
        }
        if (d == '-') {
            a0cVar.c = q2c.m0;
            return;
        }
        if (d == 65535) {
            a0cVar.l(this);
            a0cVar.i();
            a0cVar.c = q2c.a;
        } else {
            StringBuilder sb2 = pzbVar.e;
            sb2.append('-');
            sb2.append(d);
            a0cVar.c = p1cVar;
        }
    }
}
