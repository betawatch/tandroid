// default package

import j$.util.DesugarCollections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class g0h {
    public static final j1h a = new j1h();
    public static final k1h b = new k1h();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) gdh.l(j, obj);
        if (list instanceof c0h) {
            unmodifiableList = ((c0h) list).j();
        } else if (j1h.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        gdh.d(j, obj, unmodifiableList);
    }

    public abstract void b(kwg kwgVar, kwg kwgVar2, long j);
}
