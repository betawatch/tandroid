// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class fpd {
    public final fod a;
    public final gpd[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final mpd g;
    public final boolean h;
    public final boolean i;

    public fpd(fod fodVar, gpd[] gpdVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, mpd mpdVar, boolean z, boolean z2) {
        this.g = mpdVar;
        this.h = z;
        this.i = z2;
        this.a = fodVar;
        this.b = gpdVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (gpd gpdVar : this.b) {
                if (gpdVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
