// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class qvd extends hud implements Set, j$.util.Set {
    public transient yud b;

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

    @Override // hud
    public yud k() {
        yud yudVar = this.b;
        if (yudVar != null) {
            return yudVar;
        }
        yud n = n();
        this.b = n;
        return n;
    }

    public yud n() {
        Object[] array = toArray(hud.a);
        mud mudVar = yud.b;
        return yud.o(array.length, array);
    }
}
