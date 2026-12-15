// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum u4c extends c7c {
    public u4c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d == '!') {
            m4cVar.h("<!");
            m4cVar.c = c7c.J;
        } else if (d == '/') {
            m4cVar.e();
            m4cVar.c = c7c.H;
        } else {
            m4cVar.h("<");
            ul1Var.q();
            m4cVar.c = c7c.f;
        }
    }
}
