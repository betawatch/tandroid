// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum fxd extends izd {
    public fxd() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        if (!hn1Var.m('-')) {
            swdVar.c = izd.f;
        } else {
            swdVar.f('-');
            swdVar.a(izd.Q);
        }
    }
}
