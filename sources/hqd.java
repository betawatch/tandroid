// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class hqd extends yod implements Set, j$.util.Set {
    public transient ppd b;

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

    @Override // yod
    public ppd k() {
        ppd ppdVar = this.b;
        if (ppdVar != null) {
            return ppdVar;
        }
        ppd n = n();
        this.b = n;
        return n;
    }

    public ppd n() {
        Object[] array = toArray(yod.a);
        dpd dpdVar = ppd.b;
        return ppd.o(array.length, array);
    }
}
