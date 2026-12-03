// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qra extends mn4 {
    public final ora a;
    public final pra b;
    public float c = 1.0f;

    public qra(ora oraVar, pra praVar) {
        this.a = oraVar;
        this.b = praVar;
    }

    @Override // mn4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // mn4
    public final void b(Object obj, float f) {
        this.b.d(obj, f / this.c);
    }
}
