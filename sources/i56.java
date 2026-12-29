// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class i56 implements s78 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pje b;
    public final /* synthetic */ float c;

    public /* synthetic */ i56(pje pjeVar, float f, byte b) {
        this.a = b;
        this.b = pjeVar;
        this.c = f;
    }

    @Override // s78
    public final void I0(float f) {
        byte b = this.a;
        float f2 = this.c;
        pje pjeVar = this.b;
        switch (b) {
            case 0:
                pjeVar.E0 = true;
                pjeVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                pjeVar.E0 = true;
                pjeVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // s78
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
