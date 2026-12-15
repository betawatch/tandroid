// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class oif {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ekf ekfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ekfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ekfVar) != obj && atomicReferenceFieldUpdater.get(ekfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
