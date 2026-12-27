// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class ngh {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, sgh sghVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(sghVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(sghVar) != obj && atomicReferenceFieldUpdater.get(sghVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
