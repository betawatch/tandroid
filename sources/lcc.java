// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
