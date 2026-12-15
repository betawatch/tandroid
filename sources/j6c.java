// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum j6c extends a7c {
    public j6c() {
        super("BeforeDoctypePublicIdentifier", 55);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            return;
        }
        if (d == '\"') {
            k4cVar.c = a7c.u0;
            return;
        }
        if (d == '\'') {
            k4cVar.c = a7c.v0;
            return;
        }
        v4c v4cVar = a7c.a;
        if (d == '>') {
            k4cVar.m(this);
            k4cVar.j();
            k4cVar.c = v4cVar;
        } else if (d != 65535) {
            k4cVar.m(this);
            k4cVar.c = a7c.D0;
        } else {
            k4cVar.l(this);
            k4cVar.j();
            k4cVar.c = v4cVar;
        }
    }
}
