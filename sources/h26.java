// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class h26 implements e28 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final float c;

    public /* synthetic */ h26(Object obj, float f, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
    }

    @Override // e28
    public final void M(float f) {
        byte b = this.a;
        float f2 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                qrb qrbVar = (qrb) obj;
                qrbVar.B0 = true;
                qrbVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                qrb qrbVar2 = (qrb) obj;
                qrbVar2.B0 = true;
                qrbVar2.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // e28
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((qrb) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((qrb) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
