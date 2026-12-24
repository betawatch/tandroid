// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class fmf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, bof bofVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(bofVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(bofVar) != obj && atomicReferenceFieldUpdater.get(bofVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
