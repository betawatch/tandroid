// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum tfc extends rhc {
    public tfc() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        if (!on1Var.o()) {
            bfcVar.h("</");
            bfcVar.c = rhc.O;
            return;
        }
        bfcVar.d(false);
        wec wecVar = bfcVar.i;
        char i = on1Var.i();
        wecVar.getClass();
        wecVar.y(String.valueOf(i));
        bfcVar.h.append(on1Var.i());
        bfcVar.a(rhc.T);
    }
}
