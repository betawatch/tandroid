// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum r4c extends t6c {
    public r4c() {
        super("ScriptDataEscaped", 21);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            d4cVar.l(this);
            d4cVar.c = t6c.a;
            return;
        }
        char i = ul1Var.i();
        if (i == 0) {
            d4cVar.m(this);
            ul1Var.a();
            d4cVar.f((char) 65533);
        } else if (i == '-') {
            d4cVar.f('-');
            d4cVar.a(t6c.M);
        } else if (i != '<') {
            d4cVar.h(ul1Var.g('-', '<', 0));
        } else {
            d4cVar.a(t6c.O);
        }
    }
}
