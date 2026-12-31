// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class jli {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gii giiVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(giiVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(giiVar) != obj && atomicReferenceFieldUpdater.get(giiVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
