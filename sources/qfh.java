// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class qfh {
    public static c9h a;

    public static synchronized eeh a(ldh ldhVar) {
        eeh eehVar;
        synchronized (qfh.class) {
            c9h c9hVar = a;
            if (c9hVar == null) {
                c9hVar = new c9h((byte) 2);
                a = c9hVar;
            }
            eehVar = (eeh) c9hVar.c(ldhVar);
        }
        return eehVar;
    }

    public static /* synthetic */ boolean b(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, dfh dfhVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dfhVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(dfhVar) != obj && atomicReferenceFieldUpdater.get(dfhVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static synchronized eeh c() {
        eeh a2;
        synchronized (qfh.class) {
            a2 = a(new ldh());
        }
        return a2;
    }
}
