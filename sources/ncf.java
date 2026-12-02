// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class ncf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kvd kvdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(kvdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(kvdVar) != obj && atomicReferenceFieldUpdater.get(kvdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
