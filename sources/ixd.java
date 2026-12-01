// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ixd extends wsd {
    public final transient Object s;

    public ixd(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // wsd
    public final gsd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            mqd mqdVar = gsd.n;
            if (objArr[i] == null) {
                s5d.j(mm9.j(i, "at index "));
                return null;
            }
        }
        return gsd.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // wsd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new qud(this.s);
    }

    @Override // t9d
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
        return sw6.o("[", this.s.toString(), "]");
    }

    @Override // t9d
    public final yec u() {
        return new qud(this.s);
    }
}
