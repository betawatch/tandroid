// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pdh extends WeakReference {
    public final int a;

    public pdh(Exception exc) {
        super(exc, null);
        this.a = System.identityHashCode(exc);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == pdh.class) {
            if (this == obj) {
                return true;
            }
            pdh pdhVar = (pdh) obj;
            if (this.a == pdhVar.a && get() == pdhVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
