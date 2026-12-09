// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hr6 extends hs4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public hr6(o0c o0cVar, Object obj, Object obj2) {
        super(o0cVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // hs4, o0c
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // hs4, o0c
    public final l0c f(int i, l0c l0cVar, boolean z) {
        this.e.f(i, l0cVar, z);
        if (Objects.equals(l0cVar.b, this.g) && z) {
            l0cVar.b = h;
        }
        return l0cVar;
    }

    @Override // hs4, o0c
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // hs4, o0c
    public final n0c m(int i, n0c n0cVar, long j) {
        this.e.m(i, n0cVar, j);
        if (Objects.equals(n0cVar.a, this.f)) {
            n0cVar.a = n0c.p;
        }
        return n0cVar;
    }
}
