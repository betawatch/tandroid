// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class dch {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kuf kufVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(kufVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(kufVar) != obj && atomicReferenceFieldUpdater.get(kufVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
