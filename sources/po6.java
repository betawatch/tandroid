// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class po6 extends wq4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public po6(exb exbVar, Object obj, Object obj2) {
        super(exbVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // wq4, exb
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // wq4, exb
    public final bxb f(int i, bxb bxbVar, boolean z) {
        this.e.f(i, bxbVar, z);
        if (Objects.equals(bxbVar.b, this.g) && z) {
            bxbVar.b = h;
        }
        return bxbVar;
    }

    @Override // wq4, exb
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // wq4, exb
    public final dxb m(int i, dxb dxbVar, long j) {
        this.e.m(i, dxbVar, j);
        if (Objects.equals(dxbVar.a, this.f)) {
            dxbVar.a = dxb.p;
        }
        return dxbVar;
    }
}
