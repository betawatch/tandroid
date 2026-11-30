// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum qyb extends p0c {
    public qyb() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            zxbVar.e();
            zxbVar.h.append(kk1Var.i());
            zxbVar.h("<" + kk1Var.i());
            zxbVar.a(p0c.R);
            return;
        }
        if (kk1Var.m('/')) {
            zxbVar.e();
            zxbVar.a(p0c.P);
        } else {
            zxbVar.f('<');
            zxbVar.c = p0c.L;
        }
    }
}
