// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class o8e extends e7e implements Set, j$.util.Set {
    public transient v7e b;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i += next != null ? next.hashCode() : 0;
        }
        return i;
    }

    @Override // e7e
    public v7e k() {
        v7e v7eVar = this.b;
        if (v7eVar != null) {
            return v7eVar;
        }
        v7e n = n();
        this.b = n;
        return n;
    }

    public v7e n() {
        Object[] array = toArray(e7e.a);
        j7e j7eVar = v7e.b;
        return v7e.o(array.length, array);
    }
}
