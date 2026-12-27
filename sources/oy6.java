// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class oy6 extends ox4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public oy6(nud nudVar, Object obj, Object obj2) {
        super(nudVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override // ox4, nud
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // ox4, nud
    public final kud f(int i, kud kudVar, boolean z) {
        this.e.f(i, kudVar, z);
        if (Objects.equals(kudVar.b, this.g) && z) {
            kudVar.b = h;
        }
        return kudVar;
    }

    @Override // ox4, nud
    public final Object l(int i) {
        Object l = this.e.l(i);
        return Objects.equals(l, this.g) ? h : l;
    }

    @Override // ox4, nud
    public final mud m(int i, mud mudVar, long j) {
        this.e.m(i, mudVar, j);
        if (Objects.equals(mudVar.a, this.f)) {
            mudVar.a = mud.p;
        }
        return mudVar;
    }
}
