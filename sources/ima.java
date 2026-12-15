// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ima extends jma {
    public final bma f;
    public final float g;
    public final float h;
    public final /* synthetic */ kma i;

    public ima(kma kmaVar, bma bmaVar, boolean z, boolean z2) {
        this.i = kmaVar;
        this.b = false;
        this.f = bmaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // jma
    public final void a() {
        bma bmaVar = this.f;
        if (bmaVar != null) {
            float f = (this.g * bmaVar.d) + bmaVar.b;
            float f2 = (this.h * bmaVar.e) + bmaVar.c;
            kma kmaVar = this.i;
            kmaVar.c(f, f2, true);
            float[] fArr = kmaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // jma
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        bma bmaVar = this.f;
        float f3 = ((-this.g) * bmaVar.d) + bmaVar.b;
        float f4 = ((-this.h) * bmaVar.e) + bmaVar.c;
        kma kmaVar = this.i;
        kmaVar.c(f, f2, false);
        kmaVar.c(f3, f4, true);
        float[] fArr = kmaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - bmaVar.h;
        double cos = Math.cos(atan2) * l4f.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * l4f.a(f, f2, f5, f6);
        bmaVar.d = ((float) Math.abs(cos)) / 2.0f;
        bmaVar.e = ((float) Math.abs(sin)) / 2.0f;
        bmaVar.b = (f + f5) / 2.0f;
        bmaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < kmaVar.m.size(); i++) {
            ((jma) kmaVar.m.get(i)).a();
        }
    }
}
