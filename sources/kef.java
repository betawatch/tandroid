// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class kef {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, exd exdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(exdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(exdVar) != obj && atomicReferenceFieldUpdater.get(exdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
