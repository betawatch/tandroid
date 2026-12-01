// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m16 implements n18 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final float c;

    public /* synthetic */ m16(Object obj, float f, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
    }

    @Override // n18
    public final void F(float f) {
        byte b = this.a;
        float f2 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                vqb vqbVar = (vqb) obj;
                vqbVar.B0 = true;
                vqbVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                vqb vqbVar2 = (vqb) obj;
                vqbVar2.B0 = true;
                vqbVar2.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // n18
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((vqb) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((vqb) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
