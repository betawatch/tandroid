// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum g5c extends e7c {
    public g5c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        if (!ul1Var.o()) {
            o4cVar.h("</");
            o4cVar.c = e7c.L;
            return;
        }
        o4cVar.d(false);
        i4c i4cVar = o4cVar.i;
        char i = ul1Var.i();
        i4cVar.getClass();
        i4cVar.y(String.valueOf(i));
        o4cVar.h.append(ul1Var.i());
        o4cVar.a(e7c.Q);
    }
}
