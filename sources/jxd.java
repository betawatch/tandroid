// default package

import java.util.Iterator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class jxd extends xsd {
    public final transient Object s;

    public jxd(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // xsd
    public final hsd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            nqd nqdVar = hsd.n;
            if (objArr[i] == null) {
                u5d.j(nm9.j(i, "at index "));
                return null;
            }
        }
        return hsd.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // xsd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new rud(this.s);
    }

    @Override // u9d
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
        return rw6.o("[", this.s.toString(), "]");
    }

    @Override // u9d
    public final afc u() {
        return new rud(this.s);
    }
}
