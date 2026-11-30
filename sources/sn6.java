// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sn6 extends aq4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public sn6(xvb xvbVar, Object obj, Object obj2) {
        super(xvbVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // aq4, xvb
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // aq4, xvb
    public final uvb f(int i, uvb uvbVar, boolean z) {
        this.e.f(i, uvbVar, z);
        if (Objects.equals(uvbVar.b, this.g) && z) {
            uvbVar.b = h;
        }
        return uvbVar;
    }

    @Override // aq4, xvb
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // aq4, xvb
    public final wvb m(int i, wvb wvbVar, long j) {
        this.e.m(i, wvbVar, j);
        if (Objects.equals(wvbVar.a, this.f)) {
            wvbVar.a = wvb.p;
        }
        return wvbVar;
    }
}
