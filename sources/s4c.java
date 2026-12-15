// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum s4c extends a7c {
    public s4c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d == '!') {
            k4cVar.h("<!");
            k4cVar.c = a7c.J;
        } else if (d == '/') {
            k4cVar.e();
            k4cVar.c = a7c.H;
        } else {
            k4cVar.h("<");
            ul1Var.q();
            k4cVar.c = a7c.f;
        }
    }
}
