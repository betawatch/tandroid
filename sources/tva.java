// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tva extends to4 {
    public final rva a;
    public final sva b;
    public float c = 1.0f;

    public tva(rva rvaVar, sva svaVar) {
        this.a = rvaVar;
        this.b = svaVar;
    }

    @Override // to4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // to4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
