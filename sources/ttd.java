// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ttd extends ksd implements Set, j$.util.Set {
    public transient btd b;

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

    @Override // ksd
    public btd k() {
        btd btdVar = this.b;
        if (btdVar != null) {
            return btdVar;
        }
        btd n = n();
        this.b = n;
        return n;
    }

    public btd n() {
        Object[] array = toArray(ksd.a);
        psd psdVar = btd.b;
        return btd.o(array.length, array);
    }
}
