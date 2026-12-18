// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u5g extends y5g {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y5g
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) g7g.g(obj2, j);
        int size = list.size();
        List list2 = (List) g7g.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof s5g ? new q5g(size) : ((list2 instanceof p6g) && (list2 instanceof d5g)) ? ((d5g) list2).zzg(size) : new ArrayList(size);
            g7g.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                g7g.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof e7g) {
                e7g e7gVar = (e7g) list2;
                q5g q5gVar = new q5g(e7gVar.size() + size);
                q5gVar.addAll(q5gVar.b.size(), e7gVar);
                g7g.i(obj, j, q5gVar);
                arrayList = q5gVar;
            } else if ((list2 instanceof p6g) && (list2 instanceof d5g)) {
                d5g d5gVar = (d5g) list2;
                if (!((l3g) d5gVar).a) {
                    list2 = d5gVar.zzg(list2.size() + size);
                    g7g.i(obj, j, list2);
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
        g7g.i(obj, j, list);
    }
}
