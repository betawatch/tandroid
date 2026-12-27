// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum axd extends izd {
    public axd() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        char d = hn1Var.d();
        if (d == '!') {
            swdVar.h("<!");
            swdVar.c = izd.M;
        } else if (d == '/') {
            swdVar.e();
            swdVar.c = izd.K;
        } else {
            swdVar.h("<");
            hn1Var.q();
            swdVar.c = izd.f;
        }
    }
}
