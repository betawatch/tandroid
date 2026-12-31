// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class j1h extends g0h {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // g0h
    public final void b(kwg kwgVar, kwg kwgVar2, long j) {
        ArrayList arrayList;
        List list = (List) gdh.l(j, kwgVar2);
        int size = list.size();
        List list2 = (List) gdh.l(j, kwgVar);
        if (list2.isEmpty()) {
            list2 = list2 instanceof c0h ? new szg(size) : new ArrayList(size);
            gdh.d(j, kwgVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof qch) {
                qch qchVar = (qch) list2;
                szg szgVar = new szg(qchVar.a.size() + size);
                szgVar.addAll(qchVar);
                arrayList = szgVar;
            }
            gdh.d(j, kwgVar, arrayList);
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
        gdh.d(j, kwgVar, list);
    }
}
