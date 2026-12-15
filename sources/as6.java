// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class as6 extends ss4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public as6(a2c a2cVar, Object obj, Object obj2) {
        super(a2cVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // ss4, a2c
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // ss4, a2c
    public final x1c f(int i, x1c x1cVar, boolean z) {
        this.e.f(i, x1cVar, z);
        if (Objects.equals(x1cVar.b, this.g) && z) {
            x1cVar.b = h;
        }
        return x1cVar;
    }

    @Override // ss4, a2c
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // ss4, a2c
    public final z1c m(int i, z1c z1cVar, long j) {
        this.e.m(i, z1cVar, j);
        if (Objects.equals(z1cVar.a, this.f)) {
            z1cVar.a = z1c.p;
        }
        return z1cVar;
    }
}
