// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class bdf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, hff hffVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(hffVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(hffVar) != obj && atomicReferenceFieldUpdater.get(hffVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
