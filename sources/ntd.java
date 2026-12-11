// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class ntd extends esd implements Set, j$.util.Set {
    public transient vsd b;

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

    @Override // esd
    public vsd k() {
        vsd vsdVar = this.b;
        if (vsdVar != null) {
            return vsdVar;
        }
        vsd n = n();
        this.b = n;
        return n;
    }

    public vsd n() {
        Object[] array = toArray(esd.a);
        jsd jsdVar = vsd.b;
        return vsd.o(array.length, array);
    }
}
