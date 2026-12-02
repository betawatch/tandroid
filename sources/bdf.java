// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
