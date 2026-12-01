// default package

import j$.util.DesugarCollections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class cxd {
    public static final fyd a = new fyd();
    public static final gyd b = new gyd();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) dae.l(j, obj);
        if (list instanceof xwd) {
            unmodifiableList = ((xwd) list).g();
        } else if (fyd.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        dae.d(j, obj, unmodifiableList);
    }

    public abstract void b(ftd ftdVar, ftd ftdVar2, long j);
}
