// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ree extends PhantomReference {
    public final Set a;
    public final rx b;

    public /* synthetic */ ree(dn2 dn2Var, ReferenceQueue referenceQueue, Set set, rx rxVar) {
        super(dn2Var, referenceQueue);
        this.a = set;
        this.b = rxVar;
    }
}
