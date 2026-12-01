// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class uae extends WeakReference {
    public final int a;

    public uae(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == uae.class) {
            if (this == obj) {
                return true;
            }
            uae uaeVar = (uae) obj;
            if (this.a == uaeVar.a && get() == uaeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
