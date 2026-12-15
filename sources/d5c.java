// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum d5c extends c7c {
    public d5c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            m4cVar.e();
            m4cVar.h.append(ul1Var.i());
            m4cVar.h("<" + ul1Var.i());
            m4cVar.a(c7c.R);
            return;
        }
        if (ul1Var.m('/')) {
            m4cVar.e();
            m4cVar.a(c7c.P);
        } else {
            m4cVar.f('<');
            m4cVar.c = c7c.L;
        }
    }
}
