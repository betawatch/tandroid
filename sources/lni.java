// default package

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class lni {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, toi toiVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(toiVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(toiVar) != obj && atomicReferenceFieldUpdater.get(toiVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
