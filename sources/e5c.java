// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum e5c extends c7c {
    public e5c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        if (!ul1Var.o()) {
            m4cVar.h("</");
            m4cVar.c = c7c.L;
            return;
        }
        m4cVar.d(false);
        g4c g4cVar = m4cVar.i;
        char i = ul1Var.i();
        g4cVar.getClass();
        g4cVar.y(String.valueOf(i));
        m4cVar.h.append(ul1Var.i());
        m4cVar.a(c7c.Q);
    }
}
