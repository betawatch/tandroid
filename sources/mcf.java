// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class mcf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, jvd jvdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(jvdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(jvdVar) != obj && atomicReferenceFieldUpdater.get(jvdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
