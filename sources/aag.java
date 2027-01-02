// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class aag {
    public final c9g a;
    public final bag[] b;
    public final double c;
    public final int d;
    public final int e;
    public final int f;
    public final hag g;
    public final boolean h;
    public final boolean i;

    public aag(c9g c9gVar, bag[] bagVarArr, double d, int i, int i2, float f, float f2, int i3, int i4, int i5, hag hagVar, boolean z, boolean z2) {
        this.g = hagVar;
        this.h = z;
        this.i = z2;
        this.a = c9gVar;
        this.b = bagVarArr;
        this.c = d;
        this.d = i;
        this.e = i2;
        this.f = i5;
    }

    public final boolean a() {
        if (this.a.e()) {
            for (bag bagVar : this.b) {
                if (bagVar.a.e()) {
                }
            }
            return true;
        }
        return false;
    }
}
