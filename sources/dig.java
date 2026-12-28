// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class dig extends sgg implements Set, j$.util.Set {
    public transient khg b;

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

    @Override // sgg
    public khg k() {
        khg khgVar = this.b;
        if (khgVar != null) {
            return khgVar;
        }
        khg n = n();
        this.b = n;
        return n;
    }

    public khg n() {
        Object[] array = toArray(sgg.a);
        xgg xggVar = khg.b;
        return khg.o(array.length, array);
    }
}
