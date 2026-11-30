// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nfa extends ofa {
    public final gfa f;
    public final float g;
    public final float h;
    public final /* synthetic */ pfa i;

    public nfa(pfa pfaVar, gfa gfaVar, boolean z, boolean z2) {
        this.i = pfaVar;
        this.b = false;
        this.f = gfaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // ofa
    public final void a() {
        gfa gfaVar = this.f;
        if (gfaVar != null) {
            float f = (this.g * gfaVar.d) + gfaVar.b;
            float f2 = (this.h * gfaVar.e) + gfaVar.c;
            pfa pfaVar = this.i;
            pfaVar.c(f, f2, true);
            float[] fArr = pfaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // ofa
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        gfa gfaVar = this.f;
        float f3 = ((-this.g) * gfaVar.d) + gfaVar.b;
        float f4 = ((-this.h) * gfaVar.e) + gfaVar.c;
        pfa pfaVar = this.i;
        pfaVar.c(f, f2, false);
        pfaVar.c(f3, f4, true);
        float[] fArr = pfaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - gfaVar.h;
        double cos = Math.cos(atan2) * awe.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * awe.a(f, f2, f5, f6);
        gfaVar.d = ((float) Math.abs(cos)) / 2.0f;
        gfaVar.e = ((float) Math.abs(sin)) / 2.0f;
        gfaVar.b = (f + f5) / 2.0f;
        gfaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < pfaVar.m.size(); i++) {
            ((ofa) pfaVar.m.get(i)).a();
        }
    }
}
