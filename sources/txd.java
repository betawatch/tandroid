// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class txd extends PhantomReference {
    public final Set a;
    public final rv b;

    public /* synthetic */ txd(rj2 rj2Var, ReferenceQueue referenceQueue, Set set, rv rvVar) {
        super(rj2Var, referenceQueue);
        this.a = set;
        this.b = rvVar;
    }
}
