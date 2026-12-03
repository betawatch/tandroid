// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
