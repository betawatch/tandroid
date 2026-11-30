// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lz5 implements cz7 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final float c;

    public /* synthetic */ lz5(Object obj, float f, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
    }

    @Override // cz7
    public final void G(float f) {
        byte b = this.a;
        float f2 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                hob hobVar = (hob) obj;
                hobVar.B0 = true;
                hobVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                hob hobVar2 = (hob) obj;
                hobVar2.B0 = true;
                hobVar2.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // cz7
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((hob) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((hob) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
