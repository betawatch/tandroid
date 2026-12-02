// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lcc implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ucc b;

    public /* synthetic */ lcc(ucc uccVar, byte b) {
        this.a = b;
        this.b = uccVar;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        ucc uccVar = this.b;
        switch (b) {
            case 0:
                uccVar.finishFragment();
                break;
            case 1:
                uccVar.G0();
                uccVar.finishFragment();
                break;
            case 2:
                uccVar.S = "";
                uccVar.J0(false);
                break;
            case 3:
                uccVar.o0();
                break;
            default:
                uccVar.u0();
                break;
        }
    }
}
