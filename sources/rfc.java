// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum rfc extends rhc {
    public rfc() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.j()) {
            bfcVar.l(this);
            bfcVar.c = rhc.a;
            return;
        }
        char d = on1Var.d();
        pfc pfcVar = rhc.O;
        if (d == 0) {
            bfcVar.m(this);
            bfcVar.f((char) 65533);
            bfcVar.c = pfcVar;
        } else {
            if (d == '-') {
                bfcVar.f(d);
                return;
            }
            if (d == '<') {
                bfcVar.c = rhc.R;
            } else if (d != '>') {
                bfcVar.f(d);
                bfcVar.c = pfcVar;
            } else {
                bfcVar.f(d);
                bfcVar.c = rhc.f;
            }
        }
    }
}
