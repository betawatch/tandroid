// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class ajf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, qkf qkfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(qkfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(qkfVar) != obj && atomicReferenceFieldUpdater.get(qkfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
