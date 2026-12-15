// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class flf {
    public static ref a;

    public static synchronized ujf a(bjf bjfVar) {
        ujf ujfVar;
        synchronized (flf.class) {
            ref refVar = a;
            if (refVar == null) {
                refVar = new ref((byte) 2);
                a = refVar;
            }
            ujfVar = (ujf) refVar.c(bjfVar);
        }
        return ujfVar;
    }

    public static /* synthetic */ boolean b(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, prf prfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(prfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(prfVar) != obj && atomicReferenceFieldUpdater.get(prfVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static synchronized ujf c() {
        ujf a2;
        synchronized (flf.class) {
            a2 = a(new bjf());
        }
        return a2;
    }
}
