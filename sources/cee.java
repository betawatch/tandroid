// default package

import j$.util.DesugarCollections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class cee {
    public static final efe a = new efe();
    public static final ffe b = new ffe();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) bre.l(j, obj);
        if (list instanceof xde) {
            unmodifiableList = ((xde) list).j();
        } else if (efe.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        bre.d(j, obj, unmodifiableList);
    }

    public abstract void b(eae eaeVar, eae eaeVar2, long j);
}
