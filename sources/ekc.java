// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ekc implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lkc b;

    public /* synthetic */ ekc(lkc lkcVar, byte b) {
        this.a = b;
        this.b = lkcVar;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        lkc lkcVar = this.b;
        switch (b) {
            case 0:
                lkcVar.finishFragment();
                break;
            case 1:
                lkcVar.C0();
                lkcVar.finishFragment();
                break;
            case 2:
                lkcVar.R = "";
                lkcVar.F0(false);
                break;
            case 3:
                lkcVar.i0();
                break;
            default:
                lkcVar.p0();
                break;
        }
    }
}
