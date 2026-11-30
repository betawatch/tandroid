// default package

import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fwd extends srd {
    public final transient Object s;

    public fwd(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // srd
    public final drd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            jpd jpdVar = drd.n;
            if (objArr[i] == null) {
                p4d.j(jl9.j(i, "at index "));
                return null;
            }
        }
        return drd.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // srd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new mtd(this.s);
    }

    @Override // q8d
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
        return uv6.o("[", this.s.toString(), "]");
    }

    @Override // q8d
    public final tdc u() {
        return new mtd(this.s);
    }
}
