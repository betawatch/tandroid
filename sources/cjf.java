// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class cjf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, skf skfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(skfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(skfVar) != obj && atomicReferenceFieldUpdater.get(skfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
