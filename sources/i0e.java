// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class i0e extends PhantomReference {
    public final Set a;
    public final fw b;

    public /* synthetic */ i0e(ek2 ek2Var, ReferenceQueue referenceQueue, Set set, fw fwVar) {
        super(ek2Var, referenceQueue);
        this.a = set;
        this.b = fwVar;
    }
}
