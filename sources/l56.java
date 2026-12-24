// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class l56 implements n78 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hyb b;
    public final /* synthetic */ float c;

    public /* synthetic */ l56(hyb hybVar, float f, byte b) {
        this.a = b;
        this.b = hybVar;
        this.c = f;
    }

    @Override // n78
    public final void Y1(float f) {
        byte b = this.a;
        float f2 = this.c;
        hyb hybVar = this.b;
        switch (b) {
            case 0:
                hybVar.B0 = true;
                hybVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                hybVar.B0 = true;
                hybVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // n78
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
