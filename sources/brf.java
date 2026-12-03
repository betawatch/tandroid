// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class brf extends frf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // frf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) nsf.g(obj2, j);
        int size = list.size();
        List list2 = (List) nsf.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof zqf ? new xqf(size) : ((list2 instanceof wrf) && (list2 instanceof kqf)) ? ((kqf) list2).zzg(size) : new ArrayList(size);
            nsf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                nsf.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof lsf) {
                lsf lsfVar = (lsf) list2;
                xqf xqfVar = new xqf(lsfVar.size() + size);
                xqfVar.addAll(xqfVar.b.size(), lsfVar);
                nsf.i(obj, j, xqfVar);
                arrayList = xqfVar;
            } else if ((list2 instanceof wrf) && (list2 instanceof kqf)) {
                kqf kqfVar = (kqf) list2;
                if (!((sof) kqfVar).a) {
                    list2 = kqfVar.zzg(list2.size() + size);
                    nsf.i(obj, j, list2);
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
        nsf.i(obj, j, list);
    }
}
