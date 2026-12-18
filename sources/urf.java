// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class urf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, cae caeVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(caeVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(caeVar) != obj && atomicReferenceFieldUpdater.get(caeVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
