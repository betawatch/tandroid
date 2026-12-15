// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum e6c extends a7c {
    public e6c() {
        super("Doctype", 50);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        f6c f6cVar = a7c.p0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            k4cVar.c = f6cVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                k4cVar.m(this);
                k4cVar.c = f6cVar;
                return;
            }
            k4cVar.l(this);
        }
        k4cVar.m(this);
        k4cVar.m.s();
        k4cVar.j();
        k4cVar.c = a7c.a;
    }
}
