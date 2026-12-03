// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gdc implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pdc b;

    public /* synthetic */ gdc(pdc pdcVar, byte b) {
        this.a = b;
        this.b = pdcVar;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        pdc pdcVar = this.b;
        switch (b) {
            case 0:
                pdcVar.finishFragment();
                break;
            case 1:
                pdcVar.G0();
                pdcVar.finishFragment();
                break;
            case 2:
                pdcVar.S = "";
                pdcVar.J0(false);
                break;
            case 3:
                pdcVar.o0();
                break;
            default:
                pdcVar.u0();
                break;
        }
    }
}
