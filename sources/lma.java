// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lma extends mma {
    public final ema f;
    public final float g;
    public final float h;
    public final /* synthetic */ nma i;

    public lma(nma nmaVar, ema emaVar, boolean z, boolean z2) {
        this.i = nmaVar;
        this.b = false;
        this.f = emaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // mma
    public final void a() {
        ema emaVar = this.f;
        if (emaVar != null) {
            float f = (this.g * emaVar.d) + emaVar.b;
            float f2 = (this.h * emaVar.e) + emaVar.c;
            nma nmaVar = this.i;
            nmaVar.c(f, f2, true);
            float[] fArr = nmaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // mma
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        ema emaVar = this.f;
        float f3 = ((-this.g) * emaVar.d) + emaVar.b;
        float f4 = ((-this.h) * emaVar.e) + emaVar.c;
        nma nmaVar = this.i;
        nmaVar.c(f, f2, false);
        nmaVar.c(f3, f4, true);
        float[] fArr = nmaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - emaVar.h;
        double cos = Math.cos(atan2) * p4f.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * p4f.a(f, f2, f5, f6);
        emaVar.d = ((float) Math.abs(cos)) / 2.0f;
        emaVar.e = ((float) Math.abs(sin)) / 2.0f;
        emaVar.b = (f + f5) / 2.0f;
        emaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < nmaVar.m.size(); i++) {
            ((mma) nmaVar.m.get(i)).a();
        }
    }
}
