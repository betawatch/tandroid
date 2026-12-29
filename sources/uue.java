// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum uue extends wue {
    public uue() {
        super("TagOpen", 7);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        char i = yl1Var.i();
        if (i == '!') {
            gseVar.a(wue.k0);
            return;
        }
        if (i == '/') {
            gseVar.a(wue.n);
            return;
        }
        if (i == '?') {
            gseVar.a(wue.j0);
            return;
        }
        if (yl1Var.o()) {
            gseVar.d(true);
            gseVar.c = wue.r;
        } else {
            gseVar.m(this);
            gseVar.f('<');
            gseVar.c = wue.a;
        }
    }
}
