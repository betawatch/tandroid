// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum k5c extends c7c {
    public k5c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        h5c h5cVar = c7c.S;
        if (d == 0) {
            m4cVar.m(this);
            m4cVar.f((char) 65533);
            m4cVar.c = h5cVar;
            return;
        }
        if (d == '-') {
            m4cVar.f(d);
            return;
        }
        if (d == '<') {
            m4cVar.f(d);
            m4cVar.c = c7c.V;
        } else if (d == '>') {
            m4cVar.f(d);
            m4cVar.c = c7c.f;
        } else if (d != 65535) {
            m4cVar.f(d);
            m4cVar.c = h5cVar;
        } else {
            m4cVar.l(this);
            m4cVar.c = c7c.a;
        }
    }
}
