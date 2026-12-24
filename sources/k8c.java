// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum k8c extends t9c {
    public k8c() {
        super("Rcdata", 2);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char i = rl1Var.i();
        if (i == 0) {
            d7cVar.m(this);
            rl1Var.a();
            d7cVar.f((char) 65533);
        } else {
            if (i == '&') {
                d7cVar.a(t9c.d);
                return;
            }
            if (i == '<') {
                d7cVar.a(t9c.s);
            } else if (i != 65535) {
                d7cVar.h(rl1Var.g('&', '<', 0));
            } else {
                d7cVar.g(new v6c());
            }
        }
    }
}
