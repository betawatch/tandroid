// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m5b extends rt4 {
    public final k5b a;
    public final l5b b;
    public float c = 1.0f;

    public m5b(k5b k5bVar, l5b l5bVar) {
        this.a = k5bVar;
        this.b = l5bVar;
    }

    @Override // rt4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // rt4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
