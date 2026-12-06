// default package

import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class c0e extends qvd {
    public final transient Object s;

    public c0e(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // qvd
    public final bvd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            htd htdVar = bvd.n;
            if (objArr[i] == null) {
                i8d.i(to9.k(i, "at index "));
                return null;
            }
        }
        return bvd.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // qvd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new kxd(this.s);
    }

    @Override // ncd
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
        return xg4.y("[", this.s.toString(), "]");
    }

    @Override // ncd
    public final rhc u() {
        return new kxd(this.s);
    }
}
