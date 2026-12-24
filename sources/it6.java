// default package

import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class it6 extends vs4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public it6(y4c y4cVar, Object obj, Object obj2) {
        super(y4cVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // vs4, y4c
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // vs4, y4c
    public final v4c f(int i, v4c v4cVar, boolean z) {
        this.e.f(i, v4cVar, z);
        if (Objects.equals(v4cVar.b, this.g) && z) {
            v4cVar.b = h;
        }
        return v4cVar;
    }

    @Override // vs4, y4c
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // vs4, y4c
    public final x4c m(int i, x4c x4cVar, long j) {
        this.e.m(i, x4cVar, j);
        if (Objects.equals(x4cVar.a, this.f)) {
            x4cVar.a = x4c.p;
        }
        return x4cVar;
    }
}
