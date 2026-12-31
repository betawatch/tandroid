// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sga extends tga {
    public final kga f;
    public final float g;
    public final float h;
    public final /* synthetic */ uga i;

    public sga(uga ugaVar, kga kgaVar, boolean z, boolean z2) {
        this.i = ugaVar;
        this.b = false;
        this.f = kgaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // tga
    public final void a() {
        kga kgaVar = this.f;
        if (kgaVar != null) {
            float f = (this.g * kgaVar.d) + kgaVar.b;
            float f2 = (this.h * kgaVar.e) + kgaVar.c;
            uga ugaVar = this.i;
            ugaVar.c(f, f2, true);
            float[] fArr = ugaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // tga
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        kga kgaVar = this.f;
        float f3 = ((-this.g) * kgaVar.d) + kgaVar.b;
        float f4 = ((-this.h) * kgaVar.e) + kgaVar.c;
        uga ugaVar = this.i;
        ugaVar.c(f, f2, false);
        ugaVar.c(f3, f4, true);
        float[] fArr = ugaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - kgaVar.h;
        double cos = Math.cos(atan2) * n3i.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * n3i.a(f, f2, f5, f6);
        kgaVar.d = ((float) Math.abs(cos)) / 2.0f;
        kgaVar.e = ((float) Math.abs(sin)) / 2.0f;
        kgaVar.b = (f + f5) / 2.0f;
        kgaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < ugaVar.m.size(); i++) {
            ((tga) ugaVar.m.get(i)).a();
        }
    }
}
