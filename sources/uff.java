// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
