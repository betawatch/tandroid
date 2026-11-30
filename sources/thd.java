// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class thd extends zgd {
    public final transient ngd r;
    public final transient Object[] s;
    public final transient int w;

    public thd(ngd ngdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = ngdVar;
        this.s = objArr;
        this.w = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.r.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        zfd zfdVar = this.n;
        if (zfdVar == null) {
            zfdVar = new phd(this);
            this.n = zfdVar;
        }
        return zfdVar.listIterator(0);
    }

    @Override // q8d
    public final int p(Object[] objArr) {
        zfd zfdVar = this.n;
        if (zfdVar == null) {
            zfdVar = new phd(this);
            this.n = zfdVar;
        }
        return zfdVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.w;
    }
}
