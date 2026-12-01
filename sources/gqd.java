// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class gqd extends xod implements Set, j$.util.Set {
    public transient opd b;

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

    @Override // xod
    public opd k() {
        opd opdVar = this.b;
        if (opdVar != null) {
            return opdVar;
        }
        opd n = n();
        this.b = n;
        return n;
    }

    public opd n() {
        Object[] array = toArray(xod.a);
        cpd cpdVar = opd.b;
        return opd.o(array.length, array);
    }
}
