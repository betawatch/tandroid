// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h56 implements a68 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tge b;
    public final /* synthetic */ float c;

    public /* synthetic */ h56(tge tgeVar, float f, byte b) {
        this.a = b;
        this.b = tgeVar;
        this.c = f;
    }

    @Override // a68
    public final void K0(float f) {
        byte b = this.a;
        float f2 = this.c;
        tge tgeVar = this.b;
        switch (b) {
            case 0:
                tgeVar.E0 = true;
                tgeVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                tgeVar.E0 = true;
                tgeVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // a68
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = this.b.getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = this.b.getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
