// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class f26 implements d28 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final float c;

    public /* synthetic */ f26(Object obj, float f, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
    }

    @Override // d28
    public final void M(float f) {
        byte b = this.a;
        float f2 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                prb prbVar = (prb) obj;
                prbVar.B0 = true;
                prbVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                prb prbVar2 = (prb) obj;
                prbVar2.B0 = true;
                prbVar2.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // d28
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((prb) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((prb) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
