// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class avf extends evf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // evf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) mwf.g(obj2, j);
        int size = list.size();
        List list2 = (List) mwf.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof yuf ? new wuf(size) : ((list2 instanceof vvf) && (list2 instanceof juf)) ? ((juf) list2).zzg(size) : new ArrayList(size);
            mwf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                mwf.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof kwf) {
                kwf kwfVar = (kwf) list2;
                wuf wufVar = new wuf(kwfVar.size() + size);
                wufVar.addAll(wufVar.b.size(), kwfVar);
                mwf.i(obj, j, wufVar);
                arrayList = wufVar;
            } else if ((list2 instanceof vvf) && (list2 instanceof juf)) {
                juf jufVar = (juf) list2;
                if (!((rsf) jufVar).a) {
                    list2 = jufVar.zzg(list2.size() + size);
                    mwf.i(obj, j, list2);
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
        mwf.i(obj, j, list);
    }
}
