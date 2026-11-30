// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum hyb extends p0c {
    public hyb() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        if (d == '!') {
            zxbVar.h("<!");
            zxbVar.c = p0c.J;
        } else if (d == '/') {
            zxbVar.e();
            zxbVar.c = p0c.H;
        } else {
            zxbVar.h("<");
            kk1Var.q();
            zxbVar.c = p0c.f;
        }
    }
}
