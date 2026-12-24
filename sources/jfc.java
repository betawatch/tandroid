// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum jfc extends rhc {
    public jfc() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        if (d == '!') {
            bfcVar.h("<!");
            bfcVar.c = rhc.M;
        } else if (d == '/') {
            bfcVar.e();
            bfcVar.c = rhc.K;
        } else {
            bfcVar.h("<");
            on1Var.q();
            bfcVar.c = rhc.f;
        }
    }
}
