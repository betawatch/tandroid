// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jvd extends PhantomReference {
    public final Set a;
    public final sw b;

    public /* synthetic */ jvd(wj2 wj2Var, ReferenceQueue referenceQueue, Set set, sw swVar) {
        super(wj2Var, referenceQueue);
        this.a = set;
        this.b = swVar;
    }
}
