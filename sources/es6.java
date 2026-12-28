// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class es6 extends qt4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public es6(cne cneVar, Object obj, Object obj2) {
        super(cneVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // qt4, cne
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // qt4, cne
    public final zme f(int i, zme zmeVar, boolean z) {
        this.e.f(i, zmeVar, z);
        if (Objects.equals(zmeVar.b, this.g) && z) {
            zmeVar.b = h;
        }
        return zmeVar;
    }

    @Override // qt4, cne
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // qt4, cne
    public final bne m(int i, bne bneVar, long j) {
        this.e.m(i, bneVar, j);
        if (Objects.equals(bneVar.a, this.f)) {
            bneVar.a = bne.p;
        }
        return bneVar;
    }
}
