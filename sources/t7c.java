// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum t7c extends t9c {
    public t7c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.j()) {
            d7cVar.l(this);
            d7cVar.c = t9c.a;
            return;
        }
        char d = rl1Var.d();
        r7c r7cVar = t9c.L;
        if (d == 0) {
            d7cVar.m(this);
            d7cVar.f((char) 65533);
            d7cVar.c = r7cVar;
        } else {
            if (d == '-') {
                d7cVar.f(d);
                return;
            }
            if (d == '<') {
                d7cVar.c = t9c.O;
            } else if (d != '>') {
                d7cVar.f(d);
                d7cVar.c = r7cVar;
            } else {
                d7cVar.f(d);
                d7cVar.c = t9c.f;
            }
        }
    }
}
