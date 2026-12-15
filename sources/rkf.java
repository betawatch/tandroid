// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class rkf {
    public static def a;

    public static synchronized gjf a(nif nifVar) {
        gjf gjfVar;
        synchronized (rkf.class) {
            def defVar = a;
            if (defVar == null) {
                defVar = new def((byte) 2);
                a = defVar;
            }
            gjfVar = (gjf) defVar.c(nifVar);
        }
        return gjfVar;
    }

    public static /* synthetic */ boolean b(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, brf brfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(brfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(brfVar) != obj && atomicReferenceFieldUpdater.get(brfVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static synchronized gjf c() {
        gjf a2;
        synchronized (rkf.class) {
            a2 = a(new nif());
        }
        return a2;
    }
}
