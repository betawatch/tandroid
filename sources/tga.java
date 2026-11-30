// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tga extends uga {
    public final mga f;
    public final float g;
    public final float h;
    public final /* synthetic */ vga i;

    public tga(vga vgaVar, mga mgaVar, boolean z, boolean z2) {
        this.i = vgaVar;
        this.b = false;
        this.f = mgaVar;
        this.g = z ? -1.0f : 1.0f;
        this.h = z2 ? -1.0f : 1.0f;
        a();
    }

    @Override // uga
    public final void a() {
        mga mgaVar = this.f;
        if (mgaVar != null) {
            float f = (this.g * mgaVar.d) + mgaVar.b;
            float f2 = (this.h * mgaVar.e) + mgaVar.c;
            vga vgaVar = this.i;
            vgaVar.c(f, f2, true);
            float[] fArr = vgaVar.p;
            float f3 = fArr[0];
            float f4 = fArr[1];
            this.d = f3;
            this.e = f4;
        }
    }

    @Override // uga
    public final void b(float f, float f2) {
        this.d = f;
        this.e = f2;
        mga mgaVar = this.f;
        float f3 = ((-this.g) * mgaVar.d) + mgaVar.b;
        float f4 = ((-this.h) * mgaVar.e) + mgaVar.c;
        vga vgaVar = this.i;
        vgaVar.c(f, f2, false);
        vgaVar.c(f3, f4, true);
        float[] fArr = vgaVar.p;
        float f5 = fArr[0];
        float f6 = fArr[1];
        double atan2 = (3.141592653589793d - Math.atan2(f2 - f6, f - f5)) - mgaVar.h;
        double cos = Math.cos(atan2) * vxe.a(f, f2, f5, f6);
        double sin = Math.sin(atan2) * vxe.a(f, f2, f5, f6);
        mgaVar.d = ((float) Math.abs(cos)) / 2.0f;
        mgaVar.e = ((float) Math.abs(sin)) / 2.0f;
        mgaVar.b = (f + f5) / 2.0f;
        mgaVar.c = (f2 + f6) / 2.0f;
        for (int i = 0; i < vgaVar.m.size(); i++) {
            ((uga) vgaVar.m.get(i)).a();
        }
    }
}
