// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class dhf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, wzd wzdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(wzdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(wzdVar) != obj && atomicReferenceFieldUpdater.get(wzdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
