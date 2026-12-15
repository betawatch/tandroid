// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum r6c extends t6c {
    public r6c() {
        super("TagOpen", 7);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i == '!') {
            d4cVar.a(t6c.h0);
            return;
        }
        if (i == '/') {
            d4cVar.a(t6c.n);
            return;
        }
        if (i == '?') {
            d4cVar.a(t6c.g0);
            return;
        }
        if (ul1Var.o()) {
            d4cVar.d(true);
            d4cVar.c = t6c.r;
        } else {
            d4cVar.m(this);
            d4cVar.f('<');
            d4cVar.c = t6c.a;
        }
    }
}
