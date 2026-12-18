// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class da6 implements kc8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b4c b;
    public final /* synthetic */ float c;

    public /* synthetic */ da6(b4c b4cVar, float f, byte b) {
        this.a = b;
        this.b = b4cVar;
        this.c = f;
    }

    @Override // kc8
    public final void d1(float f) {
        byte b = this.a;
        float f2 = this.c;
        b4c b4cVar = this.b;
        switch (b) {
            case 0:
                b4cVar.E0 = true;
                b4cVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                b4cVar.E0 = true;
                b4cVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // kc8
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
