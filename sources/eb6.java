// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class eb6 implements ud8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hpd b;
    public final /* synthetic */ float c;

    public /* synthetic */ eb6(hpd hpdVar, float f, byte b) {
        this.a = b;
        this.b = hpdVar;
        this.c = f;
    }

    @Override // ud8
    public final void N1(float f) {
        byte b = this.a;
        float f2 = this.c;
        hpd hpdVar = this.b;
        switch (b) {
            case 0:
                hpdVar.E0 = true;
                hpdVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                hpdVar.E0 = true;
                hpdVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // ud8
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
