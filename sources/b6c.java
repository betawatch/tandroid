// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum b6c extends t6c {
    public b6c() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            d4cVar.c = t6c.t0;
            return;
        }
        if (d == '\"') {
            d4cVar.m(this);
            d4cVar.c = t6c.u0;
            return;
        }
        if (d == '\'') {
            d4cVar.m(this);
            d4cVar.c = t6c.v0;
            return;
        }
        o4c o4cVar = t6c.a;
        if (d == '>') {
            d4cVar.m(this);
            d4cVar.j();
            d4cVar.c = o4cVar;
        } else if (d != 65535) {
            d4cVar.m(this);
            d4cVar.c = t6c.D0;
        } else {
            d4cVar.l(this);
            d4cVar.j();
            d4cVar.c = o4cVar;
        }
    }
}
