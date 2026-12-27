// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum nxd extends izd {
    public nxd() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        char i = hn1Var.i();
        if (i == 0) {
            swdVar.m(this);
            hn1Var.a();
            swdVar.f((char) 65533);
        } else if (i == '-') {
            swdVar.f(i);
            swdVar.a(izd.W);
        } else if (i == '<') {
            swdVar.f(i);
            swdVar.a(izd.Y);
        } else if (i != 65535) {
            swdVar.h(hn1Var.g('-', '<', 0));
        } else {
            swdVar.l(this);
            swdVar.c = izd.a;
        }
    }
}
