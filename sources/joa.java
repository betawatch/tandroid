// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class joa extends koa {
    public final coa f;
    public final float g;
    public final float h;
    public final /* synthetic */ loa i;

    public joa(loa loaVar, coa coaVar, boolean z, boolean z2) {
        this.i = loaVar;
        this.b = false;
        this.f = coaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // koa
    public final void a() {
        coa coaVar = this.f;
        if (coaVar != null) {
            float f = (this.g * coaVar.d) + coaVar.b;
            float f2 = (this.h * coaVar.e) + coaVar.c;
            loa loaVar = this.i;
            loaVar.c(f, f2, true);
            float[] fArr = loaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // koa
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        coa coaVar = this.f;
        float f3 = ((-this.g) * coaVar.d) + coaVar.b;
        float f4 = ((-this.h) * coaVar.e) + coaVar.c;
        loa loaVar = this.i;
        loaVar.c(f, f2, false);
        loaVar.c(f3, f4, true);
        float[] fArr = loaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - coaVar.h;
        double cos = Math.cos(atan2) * t7f.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * t7f.a(f, f2, f5, f6);
        coaVar.d = ((float) Math.abs(cos)) / 2.0f;
        coaVar.e = ((float) Math.abs(sin)) / 2.0f;
        coaVar.b = (f + f5) / 2.0f;
        coaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < loaVar.m.size(); i++) {
            ((koa) loaVar.m.get(i)).a();
        }
    }
}
