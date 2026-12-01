// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class mbf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kud kudVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(kudVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(kudVar) != obj && atomicReferenceFieldUpdater.get(kudVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
