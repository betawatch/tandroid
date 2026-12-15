// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum f6c extends a7c {
    public f6c() {
        super("BeforeDoctypeName", 51);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        a4c a4cVar = k4cVar.m;
        boolean o = ul1Var.o();
        g6c g6cVar = a7c.q0;
        if (o) {
            a4cVar.s();
            k4cVar.c = g6cVar;
            return;
        }
        char d = ul1Var.d();
        if (d == 0) {
            k4cVar.m(this);
            a4cVar.s();
            a4cVar.e.append((char) 65533);
            k4cVar.c = g6cVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                k4cVar.l(this);
                a4cVar.s();
                k4cVar.j();
                k4cVar.c = a7c.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            a4cVar.s();
            a4cVar.e.append(d);
            k4cVar.c = g6cVar;
        }
    }
}
