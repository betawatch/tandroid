// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ip6 extends pr4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public ip6(wxb wxbVar, Object obj, Object obj2) {
        super(wxbVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // pr4, wxb
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // pr4, wxb
    public final txb f(int i, txb txbVar, boolean z) {
        this.e.f(i, txbVar, z);
        if (Objects.equals(txbVar.b, this.g) && z) {
            txbVar.b = h;
        }
        return txbVar;
    }

    @Override // pr4, wxb
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // pr4, wxb
    public final vxb m(int i, vxb vxbVar, long j) {
        this.e.m(i, vxbVar, j);
        if (Objects.equals(vxbVar.a, this.f)) {
            vxbVar.a = vxb.p;
        }
        return vxbVar;
    }
}
