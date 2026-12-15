// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class dlf {
    public static pef a;

    public static synchronized sjf a(zif zifVar) {
        sjf sjfVar;
        synchronized (dlf.class) {
            pef pefVar = a;
            if (pefVar == null) {
                pefVar = new pef((byte) 2);
                a = pefVar;
            }
            sjfVar = (sjf) pefVar.c(zifVar);
        }
        return sjfVar;
    }

    public static /* synthetic */ boolean b(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, nrf nrfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(nrfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(nrfVar) != obj && atomicReferenceFieldUpdater.get(nrfVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static synchronized sjf c() {
        sjf a2;
        synchronized (dlf.class) {
            a2 = a(new zif());
        }
        return a2;
    }
}
