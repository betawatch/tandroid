// default package

import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class e6e extends s1e {
    public final transient Object s;

    public e6e(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // s1e
    public final d1e A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            izd izdVar = d1e.n;
            if (objArr[i] == null) {
                hed.f(nu9.k(i, "at index "));
                return null;
            }
        }
        return d1e.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // s1e, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new m3e(this.s);
    }

    @Override // oid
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
        return ho4.x("[", this.s.toString(), "]");
    }

    @Override // oid
    public final xmc u() {
        return new m3e(this.s);
    }
}
