// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rua extends sua {
    public final kua f;
    public final float g;
    public final float h;
    public final /* synthetic */ tua i;

    public rua(tua tuaVar, kua kuaVar, boolean z, boolean z2) {
        this.i = tuaVar;
        this.b = false;
        this.f = kuaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // sua
    public final void a() {
        kua kuaVar = this.f;
        if (kuaVar != null) {
            float f = (this.g * kuaVar.d) + kuaVar.b;
            float f2 = (this.h * kuaVar.e) + kuaVar.c;
            tua tuaVar = this.i;
            tuaVar.c(f, f2, true);
            float[] fArr = tuaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // sua
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        kua kuaVar = this.f;
        float f3 = ((-this.g) * kuaVar.d) + kuaVar.b;
        float f4 = ((-this.h) * kuaVar.e) + kuaVar.c;
        tua tuaVar = this.i;
        tuaVar.c(f, f2, false);
        tuaVar.c(f3, f4, true);
        float[] fArr = tuaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - kuaVar.h;
        double cos = Math.cos(atan2) * izg.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * izg.a(f, f2, f5, f6);
        kuaVar.d = ((float) Math.abs(cos)) / 2.0f;
        kuaVar.e = ((float) Math.abs(sin)) / 2.0f;
        kuaVar.b = (f + f5) / 2.0f;
        kuaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < tuaVar.m.size(); i++) {
            ((sua) tuaVar.m.get(i)).a();
        }
    }
}
