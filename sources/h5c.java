// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum h5c extends c7c {
    public h5c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i == 0) {
            m4cVar.m(this);
            ul1Var.a();
            m4cVar.f((char) 65533);
        } else if (i == '-') {
            m4cVar.f(i);
            m4cVar.a(c7c.T);
        } else if (i == '<') {
            m4cVar.f(i);
            m4cVar.a(c7c.V);
        } else if (i != 65535) {
            m4cVar.h(ul1Var.g('-', '<', 0));
        } else {
            m4cVar.l(this);
            m4cVar.c = c7c.a;
        }
    }
}
