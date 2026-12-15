// default package

import j$.util.DesugarCollections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class l2e {
    public static final n3e a = new n3e();
    public static final o3e b = new o3e();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) lfe.l(j, obj);
        if (list instanceof g2e) {
            unmodifiableList = ((g2e) list).g();
        } else if (n3e.c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        lfe.d(j, obj, unmodifiableList);
    }

    public abstract void b(nyd nydVar, nyd nydVar2, long j);
}
