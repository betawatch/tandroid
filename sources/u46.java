// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class u46 implements q58 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pvb b;
    public final /* synthetic */ float c;

    public /* synthetic */ u46(pvb pvbVar, float f, byte b) {
        this.a = b;
        this.b = pvbVar;
        this.c = f;
    }

    @Override // q58
    public final void K1(float f) {
        byte b = this.a;
        float f2 = this.c;
        pvb pvbVar = this.b;
        switch (b) {
            case 0:
                pvbVar.B0 = true;
                pvbVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                pvbVar.B0 = true;
                pvbVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // q58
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
