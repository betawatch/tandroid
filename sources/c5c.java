// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum c5c extends a7c {
    public c5c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (!ul1Var.o()) {
            k4cVar.h("</");
            k4cVar.c = a7c.L;
            return;
        }
        k4cVar.d(false);
        e4c e4cVar = k4cVar.i;
        char i = ul1Var.i();
        e4cVar.getClass();
        e4cVar.y(String.valueOf(i));
        k4cVar.h.append(ul1Var.i());
        k4cVar.a(a7c.Q);
    }
}
