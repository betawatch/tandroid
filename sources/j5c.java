// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum j5c extends e7c {
    public j5c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i == 0) {
            o4cVar.m(this);
            ul1Var.a();
            o4cVar.f((char) 65533);
        } else if (i == '-') {
            o4cVar.f(i);
            o4cVar.a(e7c.T);
        } else if (i == '<') {
            o4cVar.f(i);
            o4cVar.a(e7c.V);
        } else if (i != 65535) {
            o4cVar.h(ul1Var.g('-', '<', 0));
        } else {
            o4cVar.l(this);
            o4cVar.c = e7c.a;
        }
    }
}
