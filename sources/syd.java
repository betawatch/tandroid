// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class syd extends PhantomReference {
    public final Set a;
    public final ew b;

    public /* synthetic */ syd(ek2 ek2Var, ReferenceQueue referenceQueue, Set set, ew ewVar) {
        super(ek2Var, referenceQueue);
        this.a = set;
        this.b = ewVar;
    }
}
