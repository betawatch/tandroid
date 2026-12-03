// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
