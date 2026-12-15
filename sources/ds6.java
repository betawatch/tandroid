// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ds6 extends vs4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public ds6(j2c j2cVar, Object obj, Object obj2) {
        super(j2cVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // vs4, j2c
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // vs4, j2c
    public final g2c f(int i, g2c g2cVar, boolean z) {
        this.e.f(i, g2cVar, z);
        if (Objects.equals(g2cVar.b, this.g) && z) {
            g2cVar.b = h;
        }
        return g2cVar;
    }

    @Override // vs4, j2c
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // vs4, j2c
    public final i2c m(int i, i2c i2cVar, long j) {
        this.e.m(i, i2cVar, j);
        if (Objects.equals(i2cVar.a, this.f)) {
            i2cVar.a = i2c.p;
        }
        return i2cVar;
    }
}
