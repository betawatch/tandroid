// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
