// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mvf extends qvf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qvf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) ywf.g(obj2, j);
        int size = list.size();
        List list2 = (List) ywf.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof kvf ? new ivf(size) : ((list2 instanceof hwf) && (list2 instanceof vuf)) ? ((vuf) list2).zzg(size) : new ArrayList(size);
            ywf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                ywf.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof wwf) {
                wwf wwfVar = (wwf) list2;
                ivf ivfVar = new ivf(wwfVar.size() + size);
                ivfVar.addAll(ivfVar.b.size(), wwfVar);
                ywf.i(obj, j, ivfVar);
                arrayList = ivfVar;
            } else if ((list2 instanceof hwf) && (list2 instanceof vuf)) {
                vuf vufVar = (vuf) list2;
                if (!((dtf) vufVar).a) {
                    list2 = vufVar.zzg(list2.size() + size);
                    ywf.i(obj, j, list2);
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
        ywf.i(obj, j, list);
    }
}
