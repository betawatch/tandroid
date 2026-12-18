// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fqc implements wd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mqc b;

    public /* synthetic */ fqc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                mqcVar.finishFragment();
                break;
            case 1:
                mqcVar.J0();
                mqcVar.finishFragment();
                break;
            case 2:
                mqcVar.U = "";
                mqcVar.M0(false);
                break;
            case 3:
                mqcVar.p0();
                break;
            default:
                mqcVar.v0();
                break;
        }
    }
}
