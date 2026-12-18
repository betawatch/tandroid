// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class qmd {
    public final rld a;
    public final rmd[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final xmd g;
    public final boolean h;
    public final boolean i;

    public qmd(rld rldVar, rmd[] rmdVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, xmd xmdVar, boolean z, boolean z2) {
        this.g = xmdVar;
        this.h = z;
        this.i = z2;
        this.a = rldVar;
        this.b = rmdVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (rmd rmdVar : this.b) {
                if (rmdVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
