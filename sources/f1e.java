// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class f1e extends PhantomReference {
    public final Set a;
    public final pw b;

    public /* synthetic */ f1e(nk2 nk2Var, ReferenceQueue referenceQueue, Set set, pw pwVar) {
        super(nk2Var, referenceQueue);
        this.a = set;
        this.b = pwVar;
    }
}
