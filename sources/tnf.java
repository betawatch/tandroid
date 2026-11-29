// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tnf extends xnf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xnf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) fpf.g(obj2, j);
        int size = list.size();
        List list2 = (List) fpf.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof rnf ? new pnf(size) : ((list2 instanceof oof) && (list2 instanceof cnf)) ? ((cnf) list2).zzg(size) : new ArrayList(size);
            fpf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                fpf.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof dpf) {
                dpf dpfVar = (dpf) list2;
                pnf pnfVar = new pnf(dpfVar.size() + size);
                pnfVar.addAll(pnfVar.b.size(), dpfVar);
                fpf.i(obj, j, pnfVar);
                arrayList = pnfVar;
            } else if ((list2 instanceof oof) && (list2 instanceof cnf)) {
                cnf cnfVar = (cnf) list2;
                if (!((klf) cnfVar).a) {
                    list2 = cnfVar.zzg(list2.size() + size);
                    fpf.i(obj, j, list2);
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
        fpf.i(obj, j, list);
    }
}
