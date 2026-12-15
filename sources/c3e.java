// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class c3e extends PhantomReference {
    public final Set a;
    public final pw b;

    public /* synthetic */ c3e(zk2 zk2Var, ReferenceQueue referenceQueue, Set set, pw pwVar) {
        super(zk2Var, referenceQueue);
        this.a = set;
        this.b = pwVar;
    }
}
