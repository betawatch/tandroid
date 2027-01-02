// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eca extends fca {
    public final wba f;
    public final float g;
    public final float h;
    public final /* synthetic */ gca i;

    public eca(gca gcaVar, wba wbaVar, boolean z, boolean z2) {
        this.i = gcaVar;
        this.b = false;
        this.f = wbaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // fca
    public final void a() {
        wba wbaVar = this.f;
        if (wbaVar != null) {
            float f = (this.g * wbaVar.d) + wbaVar.b;
            float f2 = (this.h * wbaVar.e) + wbaVar.c;
            gca gcaVar = this.i;
            gcaVar.c(f, f2, true);
            float[] fArr = gcaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // fca
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        wba wbaVar = this.f;
        float f3 = ((-this.g) * wbaVar.d) + wbaVar.b;
        float f4 = ((-this.h) * wbaVar.e) + wbaVar.c;
        gca gcaVar = this.i;
        gcaVar.c(f, f2, false);
        gcaVar.c(f3, f4, true);
        float[] fArr = gcaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - wbaVar.h;
        double cos = Math.cos(atan2) * o3i.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * o3i.a(f, f2, f5, f6);
        wbaVar.d = ((float) Math.abs(cos)) / 2.0f;
        wbaVar.e = ((float) Math.abs(sin)) / 2.0f;
        wbaVar.b = (f + f5) / 2.0f;
        wbaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < gcaVar.m.size(); i++) {
            ((fca) gcaVar.m.get(i)).a();
        }
    }
}
