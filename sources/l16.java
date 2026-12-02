// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class l16 implements o18 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final float c;

    public /* synthetic */ l16(Object obj, float f, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
    }

    @Override // o18
    public final void F(float f) {
        byte b = this.a;
        float f2 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                xqb xqbVar = (xqb) obj;
                xqbVar.B0 = true;
                xqbVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                xqb xqbVar2 = (xqb) obj;
                xqbVar2.B0 = true;
                xqbVar2.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // o18
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((xqb) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((xqb) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
