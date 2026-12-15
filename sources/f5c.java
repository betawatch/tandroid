// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum f5c extends e7c {
    public f5c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            o4cVar.e();
            o4cVar.h.append(ul1Var.i());
            o4cVar.h("<" + ul1Var.i());
            o4cVar.a(e7c.R);
            return;
        }
        if (ul1Var.m('/')) {
            o4cVar.e();
            o4cVar.a(e7c.P);
        } else {
            o4cVar.f('<');
            o4cVar.c = e7c.L;
        }
    }
}
