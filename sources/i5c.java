// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum i5c extends a7c {
    public i5c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        f5c f5cVar = a7c.S;
        if (d == 0) {
            k4cVar.m(this);
            k4cVar.f((char) 65533);
            k4cVar.c = f5cVar;
            return;
        }
        if (d == '-') {
            k4cVar.f(d);
            return;
        }
        if (d == '<') {
            k4cVar.f(d);
            k4cVar.c = a7c.V;
        } else if (d == '>') {
            k4cVar.f(d);
            k4cVar.c = a7c.f;
        } else if (d != 65535) {
            k4cVar.f(d);
            k4cVar.c = f5cVar;
        } else {
            k4cVar.l(this);
            k4cVar.c = a7c.a;
        }
    }
}
