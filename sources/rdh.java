// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class rdh {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, zvf zvfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(zvfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(zvfVar) != obj && atomicReferenceFieldUpdater.get(zvfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
