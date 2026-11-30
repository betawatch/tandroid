// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum pzb extends p0c {
    public pzb() {
        super("CommentEndDash", 47);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        pxb pxbVar = zxbVar.n;
        char d = kk1Var.d();
        ozb ozbVar = p0c.k0;
        if (d == 0) {
            zxbVar.m(this);
            StringBuilder sb = pxbVar.e;
            sb.append('-');
            sb.append((char) 65533);
            zxbVar.c = ozbVar;
            return;
        }
        if (d == '-') {
            zxbVar.c = p0c.m0;
            return;
        }
        if (d == 65535) {
            zxbVar.l(this);
            zxbVar.i();
            zxbVar.c = p0c.a;
        } else {
            StringBuilder sb2 = pxbVar.e;
            sb2.append('-');
            sb2.append(d);
            zxbVar.c = ozbVar;
        }
    }
}
