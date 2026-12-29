// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dna extends ena {
    public final vma f;
    public final float g;
    public final float h;
    public final /* synthetic */ fna i;

    public dna(fna fnaVar, vma vmaVar, boolean z, boolean z2) {
        this.i = fnaVar;
        this.b = false;
        this.f = vmaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // ena
    public final void a() {
        vma vmaVar = this.f;
        if (vmaVar != null) {
            float f = (this.g * vmaVar.d) + vmaVar.b;
            float f2 = (this.h * vmaVar.e) + vmaVar.c;
            fna fnaVar = this.i;
            fnaVar.c(f, f2, true);
            float[] fArr = fnaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // ena
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        vma vmaVar = this.f;
        float f3 = ((-this.g) * vmaVar.d) + vmaVar.b;
        float f4 = ((-this.h) * vmaVar.e) + vmaVar.c;
        fna fnaVar = this.i;
        fnaVar.c(f, f2, false);
        fnaVar.c(f3, f4, true);
        float[] fArr = fnaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - vmaVar.h;
        double cos = Math.cos(atan2) * lvh.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * lvh.a(f, f2, f5, f6);
        vmaVar.d = ((float) Math.abs(cos)) / 2.0f;
        vmaVar.e = ((float) Math.abs(sin)) / 2.0f;
        vmaVar.b = (f + f5) / 2.0f;
        vmaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < fnaVar.m.size(); i++) {
            ((ena) fnaVar.m.get(i)).a();
        }
    }
}
