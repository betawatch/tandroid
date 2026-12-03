// default package

import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class kp6 extends rr4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public kp6(wxb wxbVar, Object obj, Object obj2) {
        super(wxbVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // rr4, wxb
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // rr4, wxb
    public final txb f(int i, txb txbVar, boolean z) {
        this.e.f(i, txbVar, z);
        if (Objects.equals(txbVar.b, this.g) && z) {
            txbVar.b = h;
        }
        return txbVar;
    }

    @Override // rr4, wxb
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // rr4, wxb
    public final vxb m(int i, vxb vxbVar, long j) {
        this.e.m(i, vxbVar, j);
        if (Objects.equals(vxbVar.a, this.f)) {
            vxbVar.a = vxb.p;
        }
        return vxbVar;
    }
}
