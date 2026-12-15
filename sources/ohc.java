// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ohc implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;

    public /* synthetic */ ohc(vhc vhcVar, byte b) {
        this.a = b;
        this.b = vhcVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.finishFragment();
                break;
            case 1:
                vhcVar.C0();
                vhcVar.finishFragment();
                break;
            case 2:
                vhcVar.R = "";
                vhcVar.F0(false);
                break;
            case 3:
                vhcVar.j0();
                break;
            default:
                vhcVar.p0();
                break;
        }
    }
}
