// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum i3c extends g5c {
    public i3c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        if (!ul1Var.o()) {
            q2cVar.h("</");
            q2cVar.c = g5c.L;
            return;
        }
        q2cVar.d(false);
        l2c l2cVar = q2cVar.i;
        char i = ul1Var.i();
        l2cVar.getClass();
        l2cVar.y(String.valueOf(i));
        q2cVar.h.append(ul1Var.i());
        q2cVar.a(g5c.Q);
    }
}
