// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class hrd extends ypd implements Set, j$.util.Set {
    public transient pqd b;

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

    @Override // ypd
    public pqd k() {
        pqd pqdVar = this.b;
        if (pqdVar != null) {
            return pqdVar;
        }
        pqd n = n();
        this.b = n;
        return n;
    }

    public pqd n() {
        Object[] array = toArray(ypd.a);
        dqd dqdVar = pqd.b;
        return pqd.o(array.length, array);
    }
}
