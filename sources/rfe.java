// default package

import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rfe extends dbe {
    public final transient Object s;

    public rfe(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // dbe
    public final oae A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            u8e u8eVar = oae.n;
            if (objArr[i] == null) {
                uod.j(dg9.m(i, "at index "));
                return null;
            }
        }
        return oae.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // dbe, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new xce(this.s);
    }

    @Override // esd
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
        return yz6.m("[", this.s.toString(), "]");
    }

    @Override // esd
    public final fvc u() {
        return new xce(this.s);
    }
}
