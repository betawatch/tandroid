// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gcg extends WeakReference {
    public final int a;

    public gcg(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == gcg.class) {
            if (this == obj) {
                return true;
            }
            gcg gcgVar = (gcg) obj;
            if (this.a == gcgVar.a && get() == gcgVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
