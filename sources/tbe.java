// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
