// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rfe extends WeakReference {
    public final int a;

    public rfe(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == rfe.class) {
            if (this == obj) {
                return true;
            }
            rfe rfeVar = (rfe) obj;
            if (this.a == rfeVar.a && get() == rfeVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
