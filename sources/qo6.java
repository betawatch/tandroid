// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qo6 extends xq4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public qo6(cxb cxbVar, Object obj, Object obj2) {
        super(cxbVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // xq4, cxb
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // xq4, cxb
    public final zwb f(int i, zwb zwbVar, boolean z) {
        this.e.f(i, zwbVar, z);
        if (Objects.equals(zwbVar.b, this.g) && z) {
            zwbVar.b = h;
        }
        return zwbVar;
    }

    @Override // xq4, cxb
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // xq4, cxb
    public final bxb m(int i, bxb bxbVar, long j) {
        this.e.m(i, bxbVar, j);
        if (Objects.equals(bxbVar.a, this.f)) {
            bxbVar.a = bxb.p;
        }
        return bxbVar;
    }
}
