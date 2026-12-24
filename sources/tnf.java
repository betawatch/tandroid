// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class tnf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, xuf xufVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(xufVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(xufVar) != obj && atomicReferenceFieldUpdater.get(xufVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
