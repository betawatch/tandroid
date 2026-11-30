// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ind extends dkd {
    public final transient ngd h;
    public final transient Object[] n;
    public final transient boolean r;

    public ind(ngd ngdVar, Object[] objArr) {
        super((byte) 0);
        this.h = ngdVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.h.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // fid
    public final int h(Object[] objArr) {
        ijd ijdVar = this.f;
        if (ijdVar == null) {
            ijdVar = new dnd(this);
            this.f = ijdVar;
        }
        return ijdVar.h(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        ijd ijdVar = this.f;
        if (ijdVar == null) {
            ijdVar = new dnd(this);
            this.f = ijdVar;
        }
        return ijdVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
