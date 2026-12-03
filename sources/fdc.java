// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fdc implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ odc b;

    public /* synthetic */ fdc(odc odcVar, byte b) {
        this.a = b;
        this.b = odcVar;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        odc odcVar = this.b;
        switch (b) {
            case 0:
                odcVar.finishFragment();
                break;
            case 1:
                odcVar.G0();
                odcVar.finishFragment();
                break;
            case 2:
                odcVar.S = "";
                odcVar.J0(false);
                break;
            case 3:
                odcVar.o0();
                break;
            default:
                odcVar.u0();
                break;
        }
    }
}
