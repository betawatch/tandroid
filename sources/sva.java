// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sva extends so4 {
    public final qva a;
    public final rva b;
    public float c = 1.0f;

    public sva(qva qvaVar, rva rvaVar) {
        this.a = qvaVar;
        this.b = rvaVar;
    }

    @Override // so4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // so4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
