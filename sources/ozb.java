// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum ozb extends p0c {
    public ozb() {
        super("Comment", 46);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        pxb pxbVar = zxbVar.n;
        char i = kk1Var.i();
        if (i == 0) {
            zxbVar.m(this);
            kk1Var.a();
            pxbVar.e.append((char) 65533);
        } else if (i == '-') {
            zxbVar.a(p0c.l0);
        } else {
            if (i != 65535) {
                pxbVar.e.append(kk1Var.g('-', 0));
                return;
            }
            zxbVar.l(this);
            zxbVar.i();
            zxbVar.c = p0c.a;
        }
    }
}
