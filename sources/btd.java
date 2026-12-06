// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class btd extends srd implements Set, j$.util.Set {
    public transient jsd b;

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

    @Override // srd
    public jsd k() {
        jsd jsdVar = this.b;
        if (jsdVar != null) {
            return jsdVar;
        }
        jsd n = n();
        this.b = n;
        return n;
    }

    public jsd n() {
        Object[] array = toArray(srd.a);
        xrd xrdVar = jsd.b;
        return jsd.o(array.length, array);
    }
}
