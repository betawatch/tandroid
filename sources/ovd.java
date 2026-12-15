// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ovd extends fud implements Set, j$.util.Set {
    public transient wud b;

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

    @Override // fud
    public wud k() {
        wud wudVar = this.b;
        if (wudVar != null) {
            return wudVar;
        }
        wud n = n();
        this.b = n;
        return n;
    }

    public wud n() {
        Object[] array = toArray(fud.a);
        kud kudVar = wud.b;
        return wud.o(array.length, array);
    }
}
