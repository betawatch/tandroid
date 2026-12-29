// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class uwh {
    public static final exh a = new exh();
    public static final sxh b = new sxh();

    public abstract void a(ith ithVar, ith ithVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) d6i.l(obj, j);
        if (list instanceof zwh) {
            unmodifiableList = ((zwh) list).zze();
        } else {
            if (exh.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof s1i) && (list instanceof fvh)) {
                fvh fvhVar = (fvh) list;
                if (fvhVar.zza()) {
                    fvhVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        d6i.d(j, obj, unmodifiableList);
    }
}
