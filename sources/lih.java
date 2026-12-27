// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class lih {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, nnh nnhVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(nnhVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(nnhVar) != obj && atomicReferenceFieldUpdater.get(nnhVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
