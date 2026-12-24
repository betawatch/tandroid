// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ate extends WeakReference {
    public final int a;

    public ate(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == ate.class) {
            if (this == obj) {
                return true;
            }
            ate ateVar = (ate) obj;
            if (this.a == ateVar.a && get() == ateVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
