// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class oia extends pia {
    public final hia f;
    public final float g;
    public final float h;
    public final /* synthetic */ qia i;

    public oia(qia qiaVar, hia hiaVar, boolean z, boolean z2) {
        this.i = qiaVar;
        this.b = false;
        this.f = hiaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // pia
    public final void a() {
        hia hiaVar = this.f;
        if (hiaVar != null) {
            float f = (this.g * hiaVar.d) + hiaVar.b;
            float f2 = (this.h * hiaVar.e) + hiaVar.c;
            qia qiaVar = this.i;
            qiaVar.c(f, f2, true);
            float[] fArr = qiaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // pia
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        hia hiaVar = this.f;
        float f3 = ((-this.g) * hiaVar.d) + hiaVar.b;
        float f4 = ((-this.h) * hiaVar.e) + hiaVar.c;
        qia qiaVar = this.i;
        qiaVar.c(f, f2, false);
        qiaVar.c(f3, f4, true);
        float[] fArr = qiaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - hiaVar.h;
        double cos = Math.cos(atan2) * xze.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * xze.a(f, f2, f5, f6);
        hiaVar.d = ((float) Math.abs(cos)) / 2.0f;
        hiaVar.e = ((float) Math.abs(sin)) / 2.0f;
        hiaVar.b = (f + f5) / 2.0f;
        hiaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < qiaVar.m.size(); i++) {
            ((pia) qiaVar.m.get(i)).a();
        }
    }
}
