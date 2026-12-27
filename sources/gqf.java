// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class gqf extends wof implements Set, j$.util.Set {
    public transient npf b;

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

    @Override // wof
    public npf k() {
        npf npfVar = this.b;
        if (npfVar != null) {
            return npfVar;
        }
        npf n = n();
        this.b = n;
        return n;
    }

    public npf n() {
        Object[] array = toArray(wof.a);
        bpf bpfVar = npf.b;
        return npf.o(array.length, array);
    }
}
