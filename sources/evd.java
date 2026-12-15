// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class evd extends vtd implements Set, j$.util.Set {
    public transient mud b;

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

    @Override // vtd
    public mud k() {
        mud mudVar = this.b;
        if (mudVar != null) {
            return mudVar;
        }
        mud n = n();
        this.b = n;
        return n;
    }

    public mud n() {
        Object[] array = toArray(vtd.a);
        aud audVar = mud.b;
        return mud.o(array.length, array);
    }
}
