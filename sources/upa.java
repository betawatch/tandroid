// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class upa extends wl4 {
    public final spa a;
    public final tpa b;
    public float c = 1.0f;

    public upa(spa spaVar, tpa tpaVar) {
        this.a = spaVar;
        this.b = tpaVar;
    }

    @Override // wl4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // wl4
    public final void b(Object obj, float f) {
        this.b.d(obj, f / this.c);
    }
}
