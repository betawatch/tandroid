// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum e5c extends e7c {
    public e5c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            o4cVar.l(this);
            o4cVar.c = e7c.a;
            return;
        }
        char d = ul1Var.d();
        c5c c5cVar = e7c.L;
        if (d == 0) {
            o4cVar.m(this);
            o4cVar.f((char) 65533);
            o4cVar.c = c5cVar;
        } else {
            if (d == '-') {
                o4cVar.f(d);
                return;
            }
            if (d == '<') {
                o4cVar.c = e7c.O;
            } else if (d != '>') {
                o4cVar.f(d);
                o4cVar.c = c5cVar;
            } else {
                o4cVar.f(d);
                o4cVar.c = e7c.f;
            }
        }
    }
}
