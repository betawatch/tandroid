// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eua extends mp4 {
    public final cua a;
    public final dua b;
    public float c = 1.0f;

    public eua(cua cuaVar, dua duaVar) {
        this.a = cuaVar;
        this.b = duaVar;
    }

    @Override // mp4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // mp4
    public final void b(Object obj, float f) {
        this.b.c(obj, f / this.c);
    }
}
