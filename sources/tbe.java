// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class tbe extends WeakReference {
    public final int a;

    public tbe(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == tbe.class) {
            if (this == obj) {
                return true;
            }
            tbe tbeVar = (tbe) obj;
            if (this.a == tbeVar.a && get() == tbeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
