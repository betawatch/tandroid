// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class uff {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, cnf cnfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(cnfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(cnfVar) != obj && atomicReferenceFieldUpdater.get(cnfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
