// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kz6 extends vx4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public kz6(wcc wccVar, Object obj, Object obj2) {
        super(wccVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // vx4, wcc
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // vx4, wcc
    public final tcc f(int i, tcc tccVar, boolean z) {
        this.e.f(i, tccVar, z);
        if (Objects.equals(tccVar.b, this.g) && z) {
            tccVar.b = h;
        }
        return tccVar;
    }

    @Override // vx4, wcc
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // vx4, wcc
    public final vcc m(int i, vcc vccVar, long j) {
        this.e.m(i, vccVar, j);
        if (Objects.equals(vccVar.a, this.f)) {
            vccVar.a = vcc.p;
        }
        return vccVar;
    }
}
