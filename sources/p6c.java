// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum p6c extends a7c {
    public p6c() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            k4cVar.c = a7c.z0;
            return;
        }
        if (d == '\"') {
            k4cVar.m(this);
            k4cVar.c = a7c.A0;
            return;
        }
        if (d == '\'') {
            k4cVar.m(this);
            k4cVar.c = a7c.B0;
            return;
        }
        v4c v4cVar = a7c.a;
        if (d == '>') {
            k4cVar.m(this);
            k4cVar.j();
            k4cVar.c = v4cVar;
        } else if (d != 65535) {
            k4cVar.m(this);
            k4cVar.j();
        } else {
            k4cVar.l(this);
            k4cVar.j();
            k4cVar.c = v4cVar;
        }
    }
}
