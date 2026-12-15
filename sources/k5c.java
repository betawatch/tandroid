// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum k5c extends t6c {
    public k5c() {
        super("Rcdata", 2);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i == 0) {
            d4cVar.m(this);
            ul1Var.a();
            d4cVar.f((char) 65533);
        } else {
            if (i == '&') {
                d4cVar.a(t6c.d);
                return;
            }
            if (i == '<') {
                d4cVar.a(t6c.s);
            } else if (i != 65535) {
                d4cVar.h(ul1Var.g('&', '<', 0));
            } else {
                d4cVar.g(new u3c());
            }
        }
    }
}
