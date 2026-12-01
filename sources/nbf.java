// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class nbf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, lud ludVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ludVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ludVar) != obj && atomicReferenceFieldUpdater.get(ludVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
