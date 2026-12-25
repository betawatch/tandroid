// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class drc implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lrc b;

    public /* synthetic */ drc(lrc lrcVar, byte b) {
        this.a = b;
        this.b = lrcVar;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        lrc lrcVar = this.b;
        switch (b) {
            case 0:
                lrcVar.finishFragment();
                break;
            case 1:
                lrcVar.J0();
                lrcVar.finishFragment();
                break;
            case 2:
                lrcVar.U = "";
                lrcVar.M0(false);
                break;
            case 3:
                lrcVar.p0();
                break;
            default:
                lrcVar.w0();
                break;
        }
    }
}
