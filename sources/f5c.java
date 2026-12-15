// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum f5c extends a7c {
    public f5c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i == 0) {
            k4cVar.m(this);
            ul1Var.a();
            k4cVar.f((char) 65533);
        } else if (i == '-') {
            k4cVar.f(i);
            k4cVar.a(a7c.T);
        } else if (i == '<') {
            k4cVar.f(i);
            k4cVar.a(a7c.V);
        } else if (i != 65535) {
            k4cVar.h(ul1Var.g('-', '<', 0));
        } else {
            k4cVar.l(this);
            k4cVar.c = a7c.a;
        }
    }
}
