// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bqf extends fqf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fqf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) nrf.g(obj2, j);
        int size = list.size();
        List list2 = (List) nrf.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof zpf ? new xpf(size) : ((list2 instanceof wqf) && (list2 instanceof kpf)) ? ((kpf) list2).zzg(size) : new ArrayList(size);
            nrf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                nrf.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof lrf) {
                lrf lrfVar = (lrf) list2;
                xpf xpfVar = new xpf(lrfVar.size() + size);
                xpfVar.addAll(xpfVar.b.size(), lrfVar);
                nrf.i(obj, j, xpfVar);
                arrayList = xpfVar;
            } else if ((list2 instanceof wqf) && (list2 instanceof kpf)) {
                kpf kpfVar = (kpf) list2;
                if (!((snf) kpfVar).a) {
                    list2 = kpfVar.zzg(list2.size() + size);
                    nrf.i(obj, j, list2);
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
        nrf.i(obj, j, list);
    }
}
