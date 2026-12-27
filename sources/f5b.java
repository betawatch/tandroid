// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f5b extends kt4 {
    public final d5b a;
    public final e5b b;
    public float c = 1.0f;

    public f5b(d5b d5bVar, e5b e5bVar) {
        this.a = d5bVar;
        this.b = e5bVar;
    }

    @Override // kt4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // kt4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
