// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class e3e extends PhantomReference {
    public final Set a;
    public final pw b;

    public /* synthetic */ e3e(zk2 zk2Var, ReferenceQueue referenceQueue, Set set, pw pwVar) {
        super(zk2Var, referenceQueue);
        this.a = set;
        this.b = pwVar;
    }
}
