// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum a5c extends a7c {
    public a5c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            k4cVar.l(this);
            k4cVar.c = a7c.a;
            return;
        }
        char d = ul1Var.d();
        y4c y4cVar = a7c.L;
        if (d == 0) {
            k4cVar.m(this);
            k4cVar.f((char) 65533);
            k4cVar.c = y4cVar;
        } else {
            if (d == '-') {
                k4cVar.f(d);
                return;
            }
            if (d == '<') {
                k4cVar.c = a7c.O;
            } else if (d != '>') {
                k4cVar.f(d);
                k4cVar.c = y4cVar;
            } else {
                k4cVar.f(d);
                k4cVar.c = a7c.f;
            }
        }
    }
}
