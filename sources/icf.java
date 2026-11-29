// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class icf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ujf ujfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ujfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ujfVar) != obj && atomicReferenceFieldUpdater.get(ujfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
