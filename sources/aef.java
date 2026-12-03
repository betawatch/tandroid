// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class aef {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ggf ggfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ggfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ggfVar) != obj && atomicReferenceFieldUpdater.get(ggfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
