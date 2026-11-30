// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum n0c extends p0c {
    public n0c() {
        super("TagOpen", 7);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char i = kk1Var.i();
        if (i == '!') {
            zxbVar.a(p0c.h0);
            return;
        }
        if (i == '/') {
            zxbVar.a(p0c.n);
            return;
        }
        if (i == '?') {
            zxbVar.a(p0c.g0);
            return;
        }
        if (kk1Var.o()) {
            zxbVar.d(true);
            zxbVar.c = p0c.r;
        } else {
            zxbVar.m(this);
            zxbVar.f('<');
            zxbVar.c = p0c.a;
        }
    }
}
