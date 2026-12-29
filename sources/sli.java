// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class sli {
    public static final oli a = new oli();
    public static final qli b = new qli();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) ani.g(obj, j);
        if (list instanceof mli) {
            unmodifiableList = ((mli) list).zzd();
        } else {
            if (oli.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof jmi) && (list instanceof xki)) {
                fji fjiVar = (fji) ((xki) list);
                boolean z = fjiVar.a;
                if (z && z) {
                    fjiVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        ani.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
