// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class atf {
    public static final wsf a = new wsf();
    public static final ysf b = new ysf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) iuf.g(obj, j);
        if (list instanceof usf) {
            unmodifiableList = ((usf) list).zzd();
        } else {
            if (wsf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof rtf) && (list instanceof fsf)) {
                nqf nqfVar = (nqf) ((fsf) list);
                boolean z = nqfVar.a;
                if (z && z) {
                    nqfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        iuf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
