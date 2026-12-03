// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
