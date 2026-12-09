// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nua extends do4 {
    public final lua a;
    public final mua b;
    public float c = 1.0f;

    public nua(lua luaVar, mua muaVar) {
        this.a = luaVar;
        this.b = muaVar;
    }

    @Override // do4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // do4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
