// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum d6c extends e7c {
    public d6c() {
        super("Comment", 46);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        d4c d4cVar = o4cVar.n;
        char i = ul1Var.i();
        if (i == 0) {
            o4cVar.m(this);
            ul1Var.a();
            d4cVar.e.append((char) 65533);
        } else if (i == '-') {
            o4cVar.a(e7c.l0);
        } else {
            if (i != 65535) {
                d4cVar.e.append(ul1Var.g('-', 0));
                return;
            }
            o4cVar.l(this);
            o4cVar.i();
            o4cVar.c = e7c.a;
        }
    }
}
