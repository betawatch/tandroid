// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lt6 extends rt4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public lt6(dqe dqeVar, Object obj, Object obj2) {
        super(dqeVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // rt4, dqe
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // rt4, dqe
    public final aqe f(int i, aqe aqeVar, boolean z) {
        this.e.f(i, aqeVar, z);
        if (Objects.equals(aqeVar.b, this.g) && z) {
            aqeVar.b = h;
        }
        return aqeVar;
    }

    @Override // rt4, dqe
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // rt4, dqe
    public final cqe m(int i, cqe cqeVar, long j) {
        this.e.m(i, cqeVar, j);
        if (Objects.equals(cqeVar.a, this.f)) {
            cqeVar.a = cqe.p;
        }
        return cqeVar;
    }
}
