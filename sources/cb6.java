// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cb6 implements uc8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ynd b;
    public final /* synthetic */ float c;

    public /* synthetic */ cb6(ynd yndVar, float f, byte b) {
        this.a = b;
        this.b = yndVar;
        this.c = f;
    }

    @Override // uc8
    public final void M1(float f) {
        byte b = this.a;
        float f2 = this.c;
        ynd yndVar = this.b;
        switch (b) {
            case 0:
                yndVar.E0 = true;
                yndVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                yndVar.E0 = true;
                yndVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // uc8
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
