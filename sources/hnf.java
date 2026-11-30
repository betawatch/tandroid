// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hnf extends lnf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lnf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) tof.g(obj2, j);
        int size = list.size();
        List list2 = (List) tof.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof fnf ? new dnf(size) : ((list2 instanceof cof) && (list2 instanceof qmf)) ? ((qmf) list2).zzg(size) : new ArrayList(size);
            tof.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                tof.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof rof) {
                rof rofVar = (rof) list2;
                dnf dnfVar = new dnf(rofVar.size() + size);
                dnfVar.addAll(dnfVar.b.size(), rofVar);
                tof.i(obj, j, dnfVar);
                arrayList = dnfVar;
            } else if ((list2 instanceof cof) && (list2 instanceof qmf)) {
                qmf qmfVar = (qmf) list2;
                if (!((ykf) qmfVar).a) {
                    list2 = qmfVar.zzg(list2.size() + size);
                    tof.i(obj, j, list2);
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
        tof.i(obj, j, list);
    }
}
