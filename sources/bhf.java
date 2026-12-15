// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class bhf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, uzd uzdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(uzdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(uzdVar) != obj && atomicReferenceFieldUpdater.get(uzdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
