// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class uxa extends ro4 {
    public final sxa a;
    public final txa b;
    public float c = 1.0f;

    public uxa(sxa sxaVar, txa txaVar) {
        this.a = sxaVar;
        this.b = txaVar;
    }

    @Override // ro4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // ro4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
