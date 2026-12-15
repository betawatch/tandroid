// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class f6f {
    public static final p6f a = new p6f();
    public static final d7f b = new d7f();

    public abstract void a(t2f t2fVar, t2f t2fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) pff.l(obj, j);
        if (list instanceof k6f) {
            unmodifiableList = ((k6f) list).zze();
        } else {
            if (p6f.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof ebf) && (list instanceof q4f)) {
                q4f q4fVar = (q4f) list;
                if (q4fVar.zza()) {
                    q4fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        pff.d(j, obj, unmodifiableList);
    }
}
