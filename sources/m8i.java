// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class m8i {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, a7i a7iVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(a7iVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(a7iVar) != obj && atomicReferenceFieldUpdater.get(a7iVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
