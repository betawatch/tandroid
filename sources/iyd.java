// default package

import java.util.Iterator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class iyd extends vtd {
    public final transient Object s;

    public iyd(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // vtd
    public final gtd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            mrd mrdVar = gtd.n;
            if (objArr[i] == null) {
                h7d.j(ep9.j(i, "at index "));
                return null;
            }
        }
        return gtd.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // vtd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new pvd(this.s);
    }

    @Override // sad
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
        return en4.x("[", this.s.toString(), "]");
    }

    @Override // sad
    public final vfc u() {
        return new pvd(this.s);
    }
}
