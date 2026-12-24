// default package

import j$.util.DesugarCollections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class lfe {
    public static final nge a = new nge();
    public static final oge b = new oge();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) kse.l(j, obj);
        if (list instanceof gfe) {
            unmodifiableList = ((gfe) list).j();
        } else if (nge.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        kse.d(j, obj, unmodifiableList);
    }

    public abstract void b(mbe mbeVar, mbe mbeVar2, long j);
}
