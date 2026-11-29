// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jn6 extends aq4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public jn6(cvb cvbVar, Object obj, Object obj2) {
        super(cvbVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // aq4, cvb
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // aq4, cvb
    public final zub f(int i, zub zubVar, boolean z) {
        this.e.f(i, zubVar, z);
        if (Objects.equals(zubVar.b, this.g) && z) {
            zubVar.b = h;
        }
        return zubVar;
    }

    @Override // aq4, cvb
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // aq4, cvb
    public final bvb m(int i, bvb bvbVar, long j) {
        this.e.m(i, bvbVar, j);
        if (Objects.equals(bvbVar.a, this.f)) {
            bvbVar.a = bvb.p;
        }
        return bvbVar;
    }
}
