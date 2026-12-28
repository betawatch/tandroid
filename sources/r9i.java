// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class r9i {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, vdi vdiVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(vdiVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(vdiVar) != obj && atomicReferenceFieldUpdater.get(vdiVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
