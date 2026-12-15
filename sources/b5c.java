// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum b5c extends a7c {
    public b5c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            k4cVar.e();
            k4cVar.h.append(ul1Var.i());
            k4cVar.h("<" + ul1Var.i());
            k4cVar.a(a7c.R);
            return;
        }
        if (ul1Var.m('/')) {
            k4cVar.e();
            k4cVar.a(a7c.P);
        } else {
            k4cVar.f('<');
            k4cVar.c = a7c.L;
        }
    }
}
