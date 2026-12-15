// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum i6c extends t6c {
    public i6c() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            d4cVar.c = t6c.z0;
            return;
        }
        if (d == '\"') {
            d4cVar.m(this);
            d4cVar.c = t6c.A0;
            return;
        }
        if (d == '\'') {
            d4cVar.m(this);
            d4cVar.c = t6c.B0;
            return;
        }
        o4c o4cVar = t6c.a;
        if (d == '>') {
            d4cVar.m(this);
            d4cVar.j();
            d4cVar.c = o4cVar;
        } else if (d != 65535) {
            d4cVar.m(this);
            d4cVar.j();
        } else {
            d4cVar.l(this);
            d4cVar.j();
            d4cVar.c = o4cVar;
        }
    }
}
