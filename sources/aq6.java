// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class aq6 extends bs4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public aq6(uzb uzbVar, Object obj, Object obj2) {
        super(uzbVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // bs4, uzb
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // bs4, uzb
    public final rzb f(int i, rzb rzbVar, boolean z) {
        this.e.f(i, rzbVar, z);
        if (Objects.equals(rzbVar.b, this.g) && z) {
            rzbVar.b = h;
        }
        return rzbVar;
    }

    @Override // bs4, uzb
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // bs4, uzb
    public final tzb m(int i, tzb tzbVar, long j) {
        this.e.m(i, tzbVar, j);
        if (Objects.equals(tzbVar.a, this.f)) {
            tzbVar.a = tzb.p;
        }
        return tzbVar;
    }
}
