// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class frf {
    public static final brf a = new brf();
    public static final drf b = new drf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) nsf.g(obj, j);
        if (list instanceof zqf) {
            unmodifiableList = ((zqf) list).zzd();
        } else {
            if (brf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof wrf) && (list instanceof kqf)) {
                sof sofVar = (sof) ((kqf) list);
                boolean z = sofVar.a;
                if (z && z) {
                    sofVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        nsf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
