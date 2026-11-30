// default package

import j$.util.DesugarCollections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class hud {
    public static final jvd a = new jvd();
    public static final kvd b = new kvd();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) h7e.l(j, obj);
        if (list instanceof cud) {
            unmodifiableList = ((cud) list).g();
        } else if (jvd.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        h7e.d(j, obj, unmodifiableList);
    }

    public abstract void b(jqd jqdVar, jqd jqdVar2, long j);
}
