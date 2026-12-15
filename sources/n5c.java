// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum n5c extends t6c {
    public n5c() {
        super("SelfClosingStartTag", 41);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        o4c o4cVar = t6c.a;
        if (d == '>') {
            d4cVar.i.l = true;
            d4cVar.k();
            d4cVar.c = o4cVar;
        } else if (d == 65535) {
            d4cVar.l(this);
            d4cVar.c = o4cVar;
        } else {
            d4cVar.m(this);
            ul1Var.q();
            d4cVar.c = t6c.X;
        }
    }
}
