// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hla extends ila {
    public final ala f;
    public final float g;
    public final float h;
    public final /* synthetic */ jla i;

    public hla(jla jlaVar, ala alaVar, boolean z, boolean z2) {
        this.i = jlaVar;
        this.b = false;
        this.f = alaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // ila
    public final void a() {
        ala alaVar = this.f;
        if (alaVar != null) {
            float f = (this.g * alaVar.d) + alaVar.b;
            float f2 = (this.h * alaVar.e) + alaVar.c;
            jla jlaVar = this.i;
            jlaVar.c(f, f2, true);
            float[] fArr = jlaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // ila
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        ala alaVar = this.f;
        float f3 = ((-this.g) * alaVar.d) + alaVar.b;
        float f4 = ((-this.h) * alaVar.e) + alaVar.c;
        jla jlaVar = this.i;
        jlaVar.c(f, f2, false);
        jlaVar.c(f3, f4, true);
        float[] fArr = jlaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - alaVar.h;
        double cos = Math.cos(atan2) * srh.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * srh.a(f, f2, f5, f6);
        alaVar.d = ((float) Math.abs(cos)) / 2.0f;
        alaVar.e = ((float) Math.abs(sin)) / 2.0f;
        alaVar.b = (f + f5) / 2.0f;
        alaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < jlaVar.m.size(); i++) {
            ((ila) jlaVar.m.get(i)).a();
        }
    }
}
