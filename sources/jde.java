// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jde extends PhantomReference {
    public final Set a;
    public final rw b;

    public /* synthetic */ jde(cm2 cm2Var, ReferenceQueue referenceQueue, Set set, rw rwVar) {
        super(cm2Var, referenceQueue);
        this.a = set;
        this.b = rwVar;
    }
}
