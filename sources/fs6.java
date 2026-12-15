// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fs6 extends vs4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public fs6(l2c l2cVar, Object obj, Object obj2) {
        super(l2cVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // vs4, l2c
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // vs4, l2c
    public final i2c f(int i, i2c i2cVar, boolean z) {
        this.e.f(i, i2cVar, z);
        if (Objects.equals(i2cVar.b, this.g) && z) {
            i2cVar.b = h;
        }
        return i2cVar;
    }

    @Override // vs4, l2c
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // vs4, l2c
    public final k2c m(int i, k2c k2cVar, long j) {
        this.e.m(i, k2cVar, j);
        if (Objects.equals(k2cVar.a, this.f)) {
            k2cVar.a = k2c.p;
        }
        return k2cVar;
    }
}
