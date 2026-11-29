// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g06 implements oz7 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final float c;

    public /* synthetic */ g06(Object obj, float f, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
    }

    @Override // oz7
    public final void A(float f) {
        byte b = this.a;
        float f2 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                tob tobVar = (tob) obj;
                tobVar.B0 = true;
                tobVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                tob tobVar2 = (tob) obj;
                tobVar2.B0 = true;
                tobVar2.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // oz7
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((tob) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((tob) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
