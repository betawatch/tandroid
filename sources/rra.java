// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class rra extends on4 {
    public final pra a;
    public final qra b;
    public float c = 1.0f;

    public rra(pra praVar, qra qraVar) {
        this.a = praVar;
        this.b = qraVar;
    }

    @Override // on4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // on4
    public final void b(Object obj, float f) {
        this.b.d(obj, f / this.c);
    }
}
