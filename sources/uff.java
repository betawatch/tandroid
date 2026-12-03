// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
