// default package

import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nud extends aqd {
    public final transient Object s;

    public nud(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // aqd
    public final lpd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            rnd rndVar = lpd.n;
            if (objArr[i] == null) {
                m6d.h(ck9.k(i, "at index "));
                return null;
            }
        }
        return lpd.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // aqd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new urd(this.s);
    }

    @Override // y6d
    public final int p(Object[] objArr) {
        objArr[0] = this.s;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return me4.y("[", this.s.toString(), "]");
    }

    @Override // y6d
    public final mcc u() {
        return new urd(this.s);
    }
}
