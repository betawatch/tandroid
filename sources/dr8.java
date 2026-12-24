// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class dr8 extends vs4 {
    public final x4c f;

    public dr8(y4c y4cVar) {
        super(y4cVar);
        this.f = new x4c();
    }

    @Override // vs4, y4c
    public final v4c f(int i, v4c v4cVar, boolean z) {
        y4c y4cVar = this.e;
        v4c f = y4cVar.f(i, v4cVar, z);
        if (!y4cVar.m(f.c, this.f, 0L).a()) {
            f.f = true;
            return f;
        }
        Object obj = v4cVar.a;
        Object obj2 = v4cVar.b;
        int i2 = v4cVar.c;
        long j = v4cVar.d;
        long j2 = v4cVar.e;
        ha haVar = ha.c;
        f.h(obj, obj2, i2, j, j2, true);
        return f;
    }
}
