// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gzf extends PhantomReference {
    public final Set a;
    public final px b;

    public /* synthetic */ gzf(xm2 xm2Var, ReferenceQueue referenceQueue, Set set, px pxVar) {
        super(xm2Var, referenceQueue);
        this.a = set;
        this.b = pxVar;
    }
}
