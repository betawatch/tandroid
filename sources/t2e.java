// default package

import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class t2e extends gyd {
    public final transient Object s;

    public t2e(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // gyd
    public final qxd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            wvd wvdVar = qxd.n;
            if (objArr[i] == null) {
                zad.f(qs9.j(i, "at index "));
                return null;
            }
        }
        return qxd.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // gyd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new a0e(this.s);
    }

    @Override // cfd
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
        return jo4.x("[", this.s.toString(), "]");
    }

    @Override // cfd
    public final dkc u() {
        return new a0e(this.s);
    }
}
