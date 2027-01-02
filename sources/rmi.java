// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class rmi {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, aii aiiVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(aiiVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(aiiVar) != obj && atomicReferenceFieldUpdater.get(aiiVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
