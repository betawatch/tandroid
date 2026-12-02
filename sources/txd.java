// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
