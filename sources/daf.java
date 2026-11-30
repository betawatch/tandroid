// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class daf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, mcf mcfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(mcfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(mcfVar) != obj && atomicReferenceFieldUpdater.get(mcfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
