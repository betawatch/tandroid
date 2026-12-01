// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sxd extends PhantomReference {
    public final Set a;
    public final rv b;

    public /* synthetic */ sxd(rj2 rj2Var, ReferenceQueue referenceQueue, Set set, rv rvVar) {
        super(rj2Var, referenceQueue);
        this.a = set;
        this.b = rvVar;
    }
}
