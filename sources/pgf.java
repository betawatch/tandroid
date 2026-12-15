// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class pgf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, izd izdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(izdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(izdVar) != obj && atomicReferenceFieldUpdater.get(izdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
