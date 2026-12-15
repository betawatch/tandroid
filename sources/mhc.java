// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mhc implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ thc b;

    public /* synthetic */ mhc(thc thcVar, byte b) {
        this.a = b;
        this.b = thcVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        thc thcVar = this.b;
        switch (b) {
            case 0:
                thcVar.finishFragment();
                break;
            case 1:
                thcVar.C0();
                thcVar.finishFragment();
                break;
            case 2:
                thcVar.R = "";
                thcVar.F0(false);
                break;
            case 3:
                thcVar.j0();
                break;
            default:
                thcVar.p0();
                break;
        }
    }
}
