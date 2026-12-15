// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum t5c extends e7c {
    public t5c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        String g = ul1Var.g(e7c.G0);
        int length = g.length();
        i4c i4cVar = o4cVar.i;
        if (length > 0) {
            i4cVar.w(g);
        } else {
            i4cVar.j = true;
        }
        char d = ul1Var.d();
        if (d == 0) {
            o4cVar.m(this);
            o4cVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            o4cVar.c = e7c.e0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                o4cVar.i.v(d);
                return;
            } else {
                o4cVar.l(this);
                o4cVar.c = e7c.a;
                return;
            }
        }
        int[] c = o4cVar.c('\"', true);
        i4c i4cVar2 = o4cVar.i;
        if (c != null) {
            i4cVar2.x(c);
        } else {
            i4cVar2.v('&');
        }
    }
}
