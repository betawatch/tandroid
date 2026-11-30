// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bfe extends xde {
    public final transient ngd s;
    public final transient Object[] w;
    public final transient int x;

    public bfe(ngd ngdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = ngdVar;
        this.w = objArr;
        this.x = i;
    }

    public final bde A() {
        return new vee(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.s.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        bde bdeVar = this.n;
        if (bdeVar == null) {
            bdeVar = A();
            this.n = bdeVar;
        }
        return bdeVar.listIterator(0);
    }

    @Override // q8d
    public final int p(Object[] objArr) {
        bde bdeVar = this.n;
        if (bdeVar == null) {
            bdeVar = A();
            this.n = bdeVar;
        }
        return bdeVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
