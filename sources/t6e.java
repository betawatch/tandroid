// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class t6e extends p3e {
    public final transient a0e h;
    public final transient Object[] n;
    public final transient boolean r;

    public t6e(a0e a0eVar, Object[] objArr) {
        super((byte) 0);
        this.h = a0eVar;
        this.n = objArr;
        this.r = true;
    }

    @Override // r1e
    public final int c(Object[] objArr) {
        u2e u2eVar = this.f;
        if (u2eVar == null) {
            u2eVar = new o6e(this);
            this.f = u2eVar;
        }
        return u2eVar.c(objArr);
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
        u2e u2eVar = this.f;
        if (u2eVar == null) {
            u2eVar = new o6e(this);
            this.f = u2eVar;
        }
        return u2eVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r ? 1 : 0;
    }
}
