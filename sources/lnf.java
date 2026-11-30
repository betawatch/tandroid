// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class lnf {
    public static final hnf a = new hnf();
    public static final jnf b = new jnf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) tof.g(obj, j);
        if (list instanceof fnf) {
            unmodifiableList = ((fnf) list).zzd();
        } else {
            if (hnf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof cof) && (list instanceof qmf)) {
                ykf ykfVar = (ykf) ((qmf) list);
                boolean z = ykfVar.a;
                if (z && z) {
                    ykfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        tof.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
