// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class lnd extends bmd implements Set, j$.util.Set {
    public transient smd b;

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

    @Override // bmd
    public smd k() {
        smd smdVar = this.b;
        if (smdVar != null) {
            return smdVar;
        }
        smd n = n();
        this.b = n;
        return n;
    }

    public smd n() {
        Object[] array = toArray(bmd.a);
        gmd gmdVar = smd.b;
        return smd.o(array.length, array);
    }
}
