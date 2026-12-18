// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q3b extends ls4 {
    public final o3b a;
    public final p3b b;
    public float c = 1.0f;

    public q3b(o3b o3bVar, p3b p3bVar) {
        this.a = o3bVar;
        this.b = p3bVar;
    }

    @Override // ls4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // ls4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
