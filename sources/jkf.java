// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class jkf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, g3e g3eVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(g3eVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(g3eVar) != obj && atomicReferenceFieldUpdater.get(g3eVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
