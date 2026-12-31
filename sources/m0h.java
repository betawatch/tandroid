// default package

import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class m0h extends bwg {
    public final transient Object s;

    public m0h(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // bwg
    public final mvg A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            stg stgVar = mvg.n;
            if (objArr[i] == null) {
                scg.i(loa.k(i, "at index "));
                return null;
            }
        }
        return mvg.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // bwg, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new uxg(this.s);
    }

    @Override // edg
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
        return zo6.o("[", this.s.toString(), "]");
    }

    @Override // edg
    public final vgf u() {
        return new uxg(this.s);
    }
}
