// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public enum h1c extends q2c {
    public h1c() {
        super("Rcdata", 2);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char i = kl1Var.i();
        if (i == 0) {
            a0cVar.m(this);
            kl1Var.a();
            a0cVar.f((char) 65533);
        } else {
            if (i == '&') {
                a0cVar.a(q2c.d);
                return;
            }
            if (i == '<') {
                a0cVar.a(q2c.s);
            } else if (i != 65535) {
                a0cVar.h(kl1Var.g('&', '<', 0));
            } else {
                a0cVar.g(new rzb());
            }
        }
    }
}
