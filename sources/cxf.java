// default package

import j$.util.DesugarCollections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class cxf {
    public static final eyf a = new eyf();
    public static final fyf b = new fyf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) bag.l(j, obj);
        if (list instanceof ywf) {
            unmodifiableList = ((ywf) list).j();
        } else if (eyf.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        bag.d(j, obj, unmodifiableList);
    }

    public abstract void b(ftf ftfVar, ftf ftfVar2, long j);
}
