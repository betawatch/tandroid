// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum i5c extends t6c {
    public i5c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        String g = ul1Var.g(t6c.G0);
        int length = g.length();
        x3c x3cVar = d4cVar.i;
        if (length > 0) {
            x3cVar.w(g);
        } else {
            x3cVar.j = true;
        }
        char d = ul1Var.d();
        if (d == 0) {
            d4cVar.m(this);
            d4cVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            d4cVar.c = t6c.e0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                d4cVar.i.v(d);
                return;
            } else {
                d4cVar.l(this);
                d4cVar.c = t6c.a;
                return;
            }
        }
        int[] c = d4cVar.c('\"', true);
        x3c x3cVar2 = d4cVar.i;
        if (c != null) {
            x3cVar2.x(c);
        } else {
            x3cVar2.v('&');
        }
    }
}
