// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum l7c extends t9c {
    public l7c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        if (d == '!') {
            d7cVar.h("<!");
            d7cVar.c = t9c.J;
        } else if (d == '/') {
            d7cVar.e();
            d7cVar.c = t9c.H;
        } else {
            d7cVar.h("<");
            rl1Var.q();
            d7cVar.c = t9c.f;
        }
    }
}
