// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class i8e extends t5e {
    public final transient a0e h;
    public final transient Object[] n;
    public final transient boolean r;

    public i8e(a0e a0eVar, Object[] objArr) {
        super((byte) 1);
        this.h = a0eVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // r1e
    public final int c(Object[] objArr) {
        e5e e5eVar = this.f;
        if (e5eVar == null) {
            e5eVar = new d8e(this);
            this.f = e5eVar;
        }
        return e5eVar.c(objArr);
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        e5e e5eVar = this.f;
        if (e5eVar == null) {
            e5eVar = new d8e(this);
            this.f = e5eVar;
        }
        return e5eVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
