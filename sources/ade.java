// default package

import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ade extends o8e {
    public final transient Object s;

    public ade(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // o8e
    public final z7e A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            f6e f6eVar = z7e.n;
            if (objArr[i] == null) {
                ild.c(le9.l(i, "at index "));
                return null;
            }
        }
        return z7e.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // o8e, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new iae(this.s);
    }

    @Override // qpd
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
        return ny6.m("[", this.s.toString(), "]");
    }

    @Override // qpd
    public final xsc u() {
        return new iae(this.s);
    }
}
