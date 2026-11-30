// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class dpd extends tnd implements Set, j$.util.Set {
    public transient kod b;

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

    @Override // tnd
    public kod k() {
        kod kodVar = this.b;
        if (kodVar != null) {
            return kodVar;
        }
        kod n = n();
        this.b = n;
        return n;
    }

    public kod n() {
        Object[] array = toArray(tnd.a);
        ynd yndVar = kod.b;
        return kod.o(array.length, array);
    }
}
