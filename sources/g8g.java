// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class g8g extends k8g {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // k8g
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) s9g.g(obj2, j);
        int size = list.size();
        List list2 = (List) s9g.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof e8g ? new c8g(size) : ((list2 instanceof b9g) && (list2 instanceof p7g)) ? ((p7g) list2).zzg(size) : new ArrayList(size);
            s9g.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                s9g.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof q9g) {
                q9g q9gVar = (q9g) list2;
                c8g c8gVar = new c8g(q9gVar.size() + size);
                c8gVar.addAll(c8gVar.b.size(), q9gVar);
                s9g.i(obj, j, c8gVar);
                arrayList = c8gVar;
            } else if ((list2 instanceof b9g) && (list2 instanceof p7g)) {
                p7g p7gVar = (p7g) list2;
                if (!((x5g) p7gVar).a) {
                    list2 = p7gVar.zzg(list2.size() + size);
                    s9g.i(obj, j, list2);
                }
            }
            list2 = arrayList;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        s9g.i(obj, j, list);
    }
}
