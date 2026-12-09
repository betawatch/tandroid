// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cla extends dla {
    public final uka f;
    public final float g;
    public final float h;
    public final /* synthetic */ ela i;

    public cla(ela elaVar, uka ukaVar, boolean z, boolean z2) {
        this.i = elaVar;
        this.b = false;
        this.f = ukaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // dla
    public final void a() {
        uka ukaVar = this.f;
        if (ukaVar != null) {
            float f = (this.g * ukaVar.d) + ukaVar.b;
            float f2 = (this.h * ukaVar.e) + ukaVar.c;
            ela elaVar = this.i;
            elaVar.c(f, f2, true);
            float[] fArr = elaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // dla
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        uka ukaVar = this.f;
        float f3 = ((-this.g) * ukaVar.d) + ukaVar.b;
        float f4 = ((-this.h) * ukaVar.e) + ukaVar.c;
        ela elaVar = this.i;
        elaVar.c(f, f2, false);
        elaVar.c(f3, f4, true);
        float[] fArr = elaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - ukaVar.h;
        double cos = Math.cos(atan2) * n2f.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * n2f.a(f, f2, f5, f6);
        ukaVar.d = ((float) Math.abs(cos)) / 2.0f;
        ukaVar.e = ((float) Math.abs(sin)) / 2.0f;
        ukaVar.b = (f + f5) / 2.0f;
        ukaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < elaVar.m.size(); i++) {
            ((dla) elaVar.m.get(i)).a();
        }
    }
}
