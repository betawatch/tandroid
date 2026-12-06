// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qta extends yn4 {
    public final ota a;
    public final pta b;
    public float c = 1.0f;

    public qta(ota otaVar, pta ptaVar) {
        this.a = otaVar;
        this.b = ptaVar;
    }

    @Override // yn4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // yn4
    public final void b(Object obj, float f) {
        this.b.c(obj, f / this.c);
    }
}
