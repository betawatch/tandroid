// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o06 implements j08 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final float c;

    public /* synthetic */ o06(Object obj, float f, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
    }

    @Override // j08
    public final void E(float f) {
        byte b = this.a;
        float f2 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                ppb ppbVar = (ppb) obj;
                ppbVar.B0 = true;
                ppbVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                ppb ppbVar2 = (ppb) obj;
                ppbVar2.B0 = true;
                ppbVar2.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // j08
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((ppb) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((ppb) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
