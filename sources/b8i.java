// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class b8i {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, aqg aqgVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(aqgVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(aqgVar) != obj && atomicReferenceFieldUpdater.get(aqgVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
