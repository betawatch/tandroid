// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum kxd extends izd {
    public kxd() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        if (!hn1Var.o()) {
            swdVar.h("</");
            swdVar.c = izd.O;
            return;
        }
        swdVar.d(false);
        nwd nwdVar = swdVar.i;
        char i = hn1Var.i();
        nwdVar.getClass();
        nwdVar.y(String.valueOf(i));
        swdVar.h.append(hn1Var.i());
        swdVar.a(izd.T);
    }
}
