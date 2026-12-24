// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qh0 implements ph0 {
    public final /* synthetic */ cwa a;

    public qh0(cwa cwaVar) {
        this.a = cwaVar;
    }

    @Override // ph0
    public final void a(kv2 kv2Var) {
        boolean d = kv2Var.d();
        cwa cwaVar = this.a;
        if (d) {
            cwaVar.j(null, cwaVar.E);
            return;
        }
        rdd rddVar = cwaVar.u;
        if (rddVar != null) {
            ((r65) rddVar.b).onConnectionFailed(kv2Var);
        }
    }
}
