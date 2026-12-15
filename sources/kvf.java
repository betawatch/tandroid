// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kvf extends ovf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ovf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) wwf.g(obj2, j);
        int size = list.size();
        List list2 = (List) wwf.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof ivf ? new gvf(size) : ((list2 instanceof fwf) && (list2 instanceof tuf)) ? ((tuf) list2).zzg(size) : new ArrayList(size);
            wwf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                wwf.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof uwf) {
                uwf uwfVar = (uwf) list2;
                gvf gvfVar = new gvf(uwfVar.size() + size);
                gvfVar.addAll(gvfVar.b.size(), uwfVar);
                wwf.i(obj, j, gvfVar);
                arrayList = gvfVar;
            } else if ((list2 instanceof fwf) && (list2 instanceof tuf)) {
                tuf tufVar = (tuf) list2;
                if (!((btf) tufVar).a) {
                    list2 = tufVar.zzg(list2.size() + size);
                    wwf.i(obj, j, list2);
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
        wwf.i(obj, j, list);
    }
}
