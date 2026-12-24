// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class kkf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, g3e g3eVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(g3eVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(g3eVar) != obj && atomicReferenceFieldUpdater.get(g3eVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
