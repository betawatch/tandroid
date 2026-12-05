// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class eef {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, zwd zwdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(zwdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(zwdVar) != obj && atomicReferenceFieldUpdater.get(zwdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
