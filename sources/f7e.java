// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class f7e extends v5e implements Set, j$.util.Set {
    public transient m6e b;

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

    @Override // v5e
    public m6e k() {
        m6e m6eVar = this.b;
        if (m6eVar != null) {
            return m6eVar;
        }
        m6e n = n();
        this.b = n;
        return n;
    }

    public m6e n() {
        Object[] array = toArray(v5e.a);
        a6e a6eVar = m6e.b;
        return m6e.o(array.length, array);
    }
}
