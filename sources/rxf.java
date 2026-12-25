// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class rxf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, y2g y2gVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(y2gVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(y2gVar) != obj && atomicReferenceFieldUpdater.get(y2gVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
