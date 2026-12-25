// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class n4b extends pt4 {
    public final l4b a;
    public final m4b b;
    public float c = 1.0f;

    public n4b(l4b l4bVar, m4b m4bVar) {
        this.a = l4bVar;
        this.b = m4bVar;
    }

    @Override // pt4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // pt4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
