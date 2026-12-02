// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class rra extends nn4 {
    public final pra a;
    public final qra b;
    public float c = 1.0f;

    public rra(pra praVar, qra qraVar) {
        this.a = praVar;
        this.b = qraVar;
    }

    @Override // nn4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // nn4
    public final void b(Object obj, float f) {
        this.b.d(obj, f / this.c);
    }
}
