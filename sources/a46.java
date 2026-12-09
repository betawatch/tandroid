// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class a46 implements a58 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gub b;
    public final /* synthetic */ float c;

    public /* synthetic */ a46(gub gubVar, float f, byte b) {
        this.a = b;
        this.b = gubVar;
        this.c = f;
    }

    @Override // a58
    public final void Q(float f) {
        byte b = this.a;
        float f2 = this.c;
        gub gubVar = this.b;
        switch (b) {
            case 0:
                gubVar.B0 = true;
                gubVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                gubVar.B0 = true;
                gubVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // a58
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
