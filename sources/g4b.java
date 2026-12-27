// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g4b extends jt4 {
    public final e4b a;
    public final f4b b;
    public float c = 1.0f;

    public g4b(e4b e4bVar, f4b f4bVar) {
        this.a = e4bVar;
        this.b = f4bVar;
    }

    @Override // jt4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // jt4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
