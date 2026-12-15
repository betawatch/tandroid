// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qhc implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xhc b;

    public /* synthetic */ qhc(xhc xhcVar, byte b) {
        this.a = b;
        this.b = xhcVar;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        xhc xhcVar = this.b;
        switch (b) {
            case 0:
                xhcVar.finishFragment();
                break;
            case 1:
                xhcVar.C0();
                xhcVar.finishFragment();
                break;
            case 2:
                xhcVar.R = "";
                xhcVar.F0(false);
                break;
            case 3:
                xhcVar.j0();
                break;
            default:
                xhcVar.p0();
                break;
        }
    }
}
