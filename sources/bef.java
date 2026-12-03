// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class bef {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, hgf hgfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(hgfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(hgfVar) != obj && atomicReferenceFieldUpdater.get(hgfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
