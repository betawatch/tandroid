// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nia extends oia {
    public final gia f;
    public final float g;
    public final float h;
    public final /* synthetic */ pia i;

    public nia(pia piaVar, gia giaVar, boolean z, boolean z2) {
        this.i = piaVar;
        this.b = false;
        this.f = giaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // oia
    public final void a() {
        gia giaVar = this.f;
        if (giaVar != null) {
            float f = (this.g * giaVar.d) + giaVar.b;
            float f2 = (this.h * giaVar.e) + giaVar.c;
            pia piaVar = this.i;
            piaVar.c(f, f2, true);
            float[] fArr = piaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // oia
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        gia giaVar = this.f;
        float f3 = ((-this.g) * giaVar.d) + giaVar.b;
        float f4 = ((-this.h) * giaVar.e) + giaVar.c;
        pia piaVar = this.i;
        piaVar.c(f, f2, false);
        piaVar.c(f3, f4, true);
        float[] fArr = piaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - giaVar.h;
        double cos = Math.cos(atan2) * xze.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * xze.a(f, f2, f5, f6);
        giaVar.d = ((float) Math.abs(cos)) / 2.0f;
        giaVar.e = ((float) Math.abs(sin)) / 2.0f;
        giaVar.b = (f + f5) / 2.0f;
        giaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < piaVar.m.size(); i++) {
            ((oia) piaVar.m.get(i)).a();
        }
    }
}
