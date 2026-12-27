// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum jxd extends izd {
    public jxd() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        if (hn1Var.o()) {
            swdVar.e();
            swdVar.h.append(hn1Var.i());
            swdVar.h("<" + hn1Var.i());
            swdVar.a(izd.U);
            return;
        }
        if (hn1Var.m('/')) {
            swdVar.e();
            swdVar.a(izd.S);
        } else {
            swdVar.f('<');
            swdVar.c = izd.O;
        }
    }
}
