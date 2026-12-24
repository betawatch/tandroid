// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class huf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, rce rceVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(rceVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(rceVar) != obj && atomicReferenceFieldUpdater.get(rceVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
