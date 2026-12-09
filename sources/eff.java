// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class eff {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, xxd xxdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(xxdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(xxdVar) != obj && atomicReferenceFieldUpdater.get(xxdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
