// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pm6 extends vp4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public pm6(qub qubVar, Object obj, Object obj2) {
        super(qubVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // vp4, qub
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // vp4, qub
    public final nub f(int i, nub nubVar, boolean z) {
        this.e.f(i, nubVar, z);
        if (Objects.equals(nubVar.b, this.g) && z) {
            nubVar.b = h;
        }
        return nubVar;
    }

    @Override // vp4, qub
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // vp4, qub
    public final pub m(int i, pub pubVar, long j) {
        this.e.m(i, pubVar, j);
        if (Objects.equals(pubVar.a, this.f)) {
            pubVar.a = pub.p;
        }
        return pubVar;
    }
}
