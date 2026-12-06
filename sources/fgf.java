// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class fgf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, bif bifVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(bifVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(bifVar) != obj && atomicReferenceFieldUpdater.get(bifVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
