// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tua implements fe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;

    public /* synthetic */ tua(sxa sxaVar, byte b) {
        this.a = b;
        this.b = sxaVar;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                sxaVar.Y1();
                break;
            case 1:
                ytc.L0(sxaVar.a, sxaVar.J0, sxaVar.getContext());
                break;
            default:
                sxaVar.Y1();
                break;
        }
    }
}
