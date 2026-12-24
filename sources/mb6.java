// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mb6 implements zd8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d6c b;
    public final /* synthetic */ float c;

    public /* synthetic */ mb6(d6c d6cVar, float f, byte b) {
        this.a = b;
        this.b = d6cVar;
        this.c = f;
    }

    @Override // zd8
    public final void K1(float f) {
        byte b = this.a;
        float f2 = this.c;
        d6c d6cVar = this.b;
        switch (b) {
            case 0:
                d6cVar.E0 = true;
                d6cVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                d6cVar.E0 = true;
                d6cVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // zd8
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
