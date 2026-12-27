// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum qxd extends izd {
    public qxd() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        char d = hn1Var.d();
        nxd nxdVar = izd.V;
        if (d == 0) {
            swdVar.m(this);
            swdVar.f((char) 65533);
            swdVar.c = nxdVar;
            return;
        }
        if (d == '-') {
            swdVar.f(d);
            return;
        }
        if (d == '<') {
            swdVar.f(d);
            swdVar.c = izd.Y;
        } else if (d == '>') {
            swdVar.f(d);
            swdVar.c = izd.f;
        } else if (d != 65535) {
            swdVar.f(d);
            swdVar.c = nxdVar;
        } else {
            swdVar.l(this);
            swdVar.c = izd.a;
        }
    }
}
