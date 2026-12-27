// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class eyf extends cxf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cxf
    public final void b(ftf ftfVar, ftf ftfVar2, long j) {
        ArrayList arrayList;
        List list = (List) bag.l(j, ftfVar2);
        int size = list.size();
        List list2 = (List) bag.l(j, ftfVar);
        if (list2.isEmpty()) {
            list2 = list2 instanceof ywf ? new nwf(size) : new ArrayList(size);
            bag.d(j, ftfVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof m9g) {
                m9g m9gVar = (m9g) list2;
                nwf nwfVar = new nwf(m9gVar.a.size() + size);
                nwfVar.addAll(m9gVar);
                arrayList = nwfVar;
            }
            bag.d(j, ftfVar, arrayList);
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
        bag.d(j, ftfVar, list);
    }
}
