// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum t4c extends a7c {
    public t4c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            k4cVar.d(false);
            k4cVar.c = a7c.I;
        } else {
            k4cVar.h("</");
            k4cVar.c = a7c.f;
        }
    }
}
