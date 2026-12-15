// default package

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class svd extends jud implements Set, j$.util.Set {
    public transient avd b;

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

    @Override // jud
    public avd k() {
        avd avdVar = this.b;
        if (avdVar != null) {
            return avdVar;
        }
        avd n = n();
        this.b = n;
        return n;
    }

    public avd n() {
        Object[] array = toArray(jud.a);
        oud oudVar = avd.b;
        return avd.o(array.length, array);
    }
}
