// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class a9f {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, asd asdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(asdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(asdVar) != obj && atomicReferenceFieldUpdater.get(asdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
