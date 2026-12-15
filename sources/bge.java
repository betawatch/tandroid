// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bge extends WeakReference {
    public final int a;

    public bge(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == bge.class) {
            if (this == obj) {
                return true;
            }
            bge bgeVar = (bge) obj;
            if (this.a == bgeVar.a && get() == bgeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
