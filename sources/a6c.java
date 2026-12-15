// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum a6c extends t6c {
    public a6c() {
        super("AfterDoctypeName", 53);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        boolean j = ul1Var.j();
        o4c o4cVar = t6c.a;
        if (j) {
            d4cVar.l(this);
            d4cVar.j();
            d4cVar.c = o4cVar;
            return;
        }
        if (ul1Var.n('\t', '\n', '\r', '\f', ' ')) {
            ul1Var.a();
            return;
        }
        if (ul1Var.m('>')) {
            d4cVar.j();
            d4cVar.a(o4cVar);
        } else if (ul1Var.l("PUBLIC")) {
            d4cVar.c = t6c.s0;
        } else if (ul1Var.l("SYSTEM")) {
            d4cVar.c = t6c.y0;
        } else {
            d4cVar.m(this);
            d4cVar.a(t6c.D0);
        }
    }
}
