// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum s4c extends t6c {
    public s4c() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            d4cVar.l(this);
            d4cVar.c = t6c.a;
            return;
        }
        char d = ul1Var.d();
        r4c r4cVar = t6c.L;
        if (d == 0) {
            d4cVar.m(this);
            d4cVar.f((char) 65533);
            d4cVar.c = r4cVar;
        } else if (d == '-') {
            d4cVar.f(d);
            d4cVar.c = t6c.N;
        } else if (d == '<') {
            d4cVar.c = t6c.O;
        } else {
            d4cVar.f(d);
            d4cVar.c = r4cVar;
        }
    }
}
