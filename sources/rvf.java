// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class rvf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, dwf dwfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dwfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(dwfVar) != obj && atomicReferenceFieldUpdater.get(dwfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
