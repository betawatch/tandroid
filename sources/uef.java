// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class uef {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, cmf cmfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(cmfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(cmfVar) != obj && atomicReferenceFieldUpdater.get(cmfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
