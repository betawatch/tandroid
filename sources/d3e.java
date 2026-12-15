// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class d3e extends b2e {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b2e
    public final void b(dyd dydVar, dyd dydVar2, long j) {
        ArrayList arrayList;
        List list = (List) bfe.l(j, dydVar2);
        int size = list.size();
        List list2 = (List) bfe.l(j, dydVar);
        if (list2.isEmpty()) {
            list2 = list2 instanceof w1e ? new l1e(size) : new ArrayList(size);
            bfe.d(j, dydVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof lee) {
                lee leeVar = (lee) list2;
                l1e l1eVar = new l1e(leeVar.a.size() + size);
                l1eVar.addAll(leeVar);
                arrayList = l1eVar;
            }
            bfe.d(j, dydVar, arrayList);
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
        bfe.d(j, dydVar, list);
    }
}
