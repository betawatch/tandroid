// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class pif {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, qpf qpfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(qpfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(qpfVar) != obj && atomicReferenceFieldUpdater.get(qpfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
