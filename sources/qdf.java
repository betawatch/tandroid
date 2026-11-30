// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class qdf {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, alf alfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(alfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(alfVar) != obj && atomicReferenceFieldUpdater.get(alfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
