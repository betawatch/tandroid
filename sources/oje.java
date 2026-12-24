// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class oje extends WeakReference {
    public final int a;

    public oje(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == oje.class) {
            if (this == obj) {
                return true;
            }
            oje ojeVar = (oje) obj;
            if (this.a == ojeVar.a && get() == ojeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
