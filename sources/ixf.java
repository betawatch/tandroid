// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ixf extends wsf {
    public final transient Object s;

    public ixf(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // wsf
    public final gsf A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            mqf mqfVar = gsf.n;
            if (objArr[i] == null) {
                j9f.i(uwb.i(i, "at index "));
                return null;
            }
        }
        return gsf.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // wsf, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new quf(this.s);
    }

    @Override // v9f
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
        return cz6.n("[", this.s.toString(), "]");
    }

    @Override // v9f
    public final xce u() {
        return new quf(this.s);
    }
}
