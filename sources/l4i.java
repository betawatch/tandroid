// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class l4i {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gmg gmgVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(gmgVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(gmgVar) != obj && atomicReferenceFieldUpdater.get(gmgVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
