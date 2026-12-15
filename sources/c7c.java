// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum c7c extends e7c {
    public c7c() {
        super("TagOpen", 7);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i == '!') {
            o4cVar.a(e7c.h0);
            return;
        }
        if (i == '/') {
            o4cVar.a(e7c.n);
            return;
        }
        if (i == '?') {
            o4cVar.a(e7c.g0);
            return;
        }
        if (ul1Var.o()) {
            o4cVar.d(true);
            o4cVar.c = e7c.r;
        } else {
            o4cVar.m(this);
            o4cVar.f('<');
            o4cVar.c = e7c.a;
        }
    }
}
