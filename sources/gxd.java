// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum gxd extends izd {
    public gxd() {
        super("ScriptDataEscaped", 21);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        if (hn1Var.j()) {
            swdVar.l(this);
            swdVar.c = izd.a;
            return;
        }
        char i = hn1Var.i();
        if (i == 0) {
            swdVar.m(this);
            hn1Var.a();
            swdVar.f((char) 65533);
        } else if (i == '-') {
            swdVar.f('-');
            swdVar.a(izd.P);
        } else if (i != '<') {
            swdVar.h(hn1Var.g('-', '<', 0));
        } else {
            swdVar.a(izd.R);
        }
    }
}
