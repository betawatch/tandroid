// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jb6 implements zc8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w4c b;
    public final /* synthetic */ float c;

    public /* synthetic */ jb6(w4c w4cVar, float f, byte b) {
        this.a = b;
        this.b = w4cVar;
        this.c = f;
    }

    @Override // zc8
    public final void J1(float f) {
        byte b = this.a;
        float f2 = this.c;
        w4c w4cVar = this.b;
        switch (b) {
            case 0:
                w4cVar.E0 = true;
                w4cVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                w4cVar.E0 = true;
                w4cVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // zc8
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
