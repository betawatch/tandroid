// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class uhi extends yhi {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yhi
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) gji.g(obj2, j);
        int size = list.size();
        List list2 = (List) gji.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof shi ? new qhi(size) : ((list2 instanceof pii) && (list2 instanceof dhi)) ? ((dhi) list2).zzg(size) : new ArrayList(size);
            gji.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                gji.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof eji) {
                eji ejiVar = (eji) list2;
                qhi qhiVar = new qhi(ejiVar.size() + size);
                qhiVar.addAll(qhiVar.b.size(), ejiVar);
                gji.i(obj, j, qhiVar);
                arrayList = qhiVar;
            } else if ((list2 instanceof pii) && (list2 instanceof dhi)) {
                dhi dhiVar = (dhi) list2;
                if (!((lfi) dhiVar).a) {
                    list2 = dhiVar.zzg(list2.size() + size);
                    gji.i(obj, j, list2);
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
        gji.i(obj, j, list);
    }
}
