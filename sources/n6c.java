// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum n6c extends t6c {
    public n6c() {
        super("BogusDoctype", 65);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        o4c o4cVar = t6c.a;
        if (d == '>') {
            d4cVar.j();
            d4cVar.c = o4cVar;
        } else {
            if (d != 65535) {
                return;
            }
            d4cVar.j();
            d4cVar.c = o4cVar;
        }
    }
}
