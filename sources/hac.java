// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hac implements fe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rac b;

    public /* synthetic */ hac(rac racVar, byte b) {
        this.a = b;
        this.b = racVar;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        rac racVar = this.b;
        switch (b) {
            case 0:
                racVar.finishFragment();
                break;
            case 1:
                racVar.G0();
                racVar.finishFragment();
                break;
            case 2:
                racVar.S = "";
                racVar.J0(false);
                break;
            case 3:
                racVar.o0();
                break;
            default:
                racVar.u0();
                break;
        }
    }
}
