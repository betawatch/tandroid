// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class npg extends PhantomReference {
    public final Set a;
    public final bx b;

    public /* synthetic */ npg(jk2 jk2Var, ReferenceQueue referenceQueue, Set set, bx bxVar) {
        super(jk2Var, referenceQueue);
        this.a = set;
        this.b = bxVar;
    }
}
