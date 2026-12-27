// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum ixd extends izd {
    public ixd() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        if (hn1Var.j()) {
            swdVar.l(this);
            swdVar.c = izd.a;
            return;
        }
        char d = hn1Var.d();
        gxd gxdVar = izd.O;
        if (d == 0) {
            swdVar.m(this);
            swdVar.f((char) 65533);
            swdVar.c = gxdVar;
        } else {
            if (d == '-') {
                swdVar.f(d);
                return;
            }
            if (d == '<') {
                swdVar.c = izd.R;
            } else if (d != '>') {
                swdVar.f(d);
                swdVar.c = gxdVar;
            } else {
                swdVar.f(d);
                swdVar.c = izd.f;
            }
        }
    }
}
