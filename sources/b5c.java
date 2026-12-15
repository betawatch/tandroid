// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum b5c extends t6c {
    public b5c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        y4c y4cVar = t6c.S;
        if (d == 0) {
            d4cVar.m(this);
            d4cVar.f((char) 65533);
            d4cVar.c = y4cVar;
            return;
        }
        if (d == '-') {
            d4cVar.f(d);
            return;
        }
        if (d == '<') {
            d4cVar.f(d);
            d4cVar.c = t6c.V;
        } else if (d == '>') {
            d4cVar.f(d);
            d4cVar.c = t6c.f;
        } else if (d != 65535) {
            d4cVar.f(d);
            d4cVar.c = y4cVar;
        } else {
            d4cVar.l(this);
            d4cVar.c = t6c.a;
        }
    }
}
