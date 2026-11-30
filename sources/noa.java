// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class noa extends rl4 {
    public final loa a;
    public final moa b;
    public float c = 1.0f;

    public noa(loa loaVar, moa moaVar) {
        this.a = loaVar;
        this.b = moaVar;
    }

    @Override // rl4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // rl4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
