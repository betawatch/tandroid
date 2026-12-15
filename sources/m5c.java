// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum m5c extends e7c {
    public m5c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        j5c j5cVar = e7c.S;
        if (d == 0) {
            o4cVar.m(this);
            o4cVar.f((char) 65533);
            o4cVar.c = j5cVar;
            return;
        }
        if (d == '-') {
            o4cVar.f(d);
            return;
        }
        if (d == '<') {
            o4cVar.f(d);
            o4cVar.c = e7c.V;
        } else if (d == '>') {
            o4cVar.f(d);
            o4cVar.c = e7c.f;
        } else if (d != 65535) {
            o4cVar.f(d);
            o4cVar.c = j5cVar;
        } else {
            o4cVar.l(this);
            o4cVar.c = e7c.a;
        }
    }
}
