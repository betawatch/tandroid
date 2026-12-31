// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gef implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nef b;

    public /* synthetic */ gef(nef nefVar, byte b) {
        this.a = b;
        this.b = nefVar;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        nef nefVar = this.b;
        switch (b) {
            case 0:
                nefVar.J0();
                nefVar.finishFragment();
                break;
            case 1:
                nefVar.U = "";
                nefVar.M0(false);
                break;
            case 2:
                nefVar.p0();
                break;
            case 3:
                nefVar.v0();
                break;
            default:
                nefVar.finishFragment();
                break;
        }
    }
}
