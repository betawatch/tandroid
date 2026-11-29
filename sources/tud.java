// default package

import j$.util.DesugarCollections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class tud {
    public static final wvd a = new wvd();
    public static final xvd b = new xvd();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) v7e.l(j, obj);
        if (list instanceof oud) {
            unmodifiableList = ((oud) list).g();
        } else if (wvd.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        v7e.d(j, obj, unmodifiableList);
    }

    public abstract void b(vqd vqdVar, vqd vqdVar2, long j);
}
