// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
