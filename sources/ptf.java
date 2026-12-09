// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ptf extends ttf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ttf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) bvf.g(obj2, j);
        int size = list.size();
        List list2 = (List) bvf.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof ntf ? new ltf(size) : ((list2 instanceof kuf) && (list2 instanceof ysf)) ? ((ysf) list2).zzg(size) : new ArrayList(size);
            bvf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                bvf.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof zuf) {
                zuf zufVar = (zuf) list2;
                ltf ltfVar = new ltf(zufVar.size() + size);
                ltfVar.addAll(ltfVar.b.size(), zufVar);
                bvf.i(obj, j, ltfVar);
                arrayList = ltfVar;
            } else if ((list2 instanceof kuf) && (list2 instanceof ysf)) {
                ysf ysfVar = (ysf) list2;
                if (!((grf) ysfVar).a) {
                    list2 = ysfVar.zzg(list2.size() + size);
                    bvf.i(obj, j, list2);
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
        bvf.i(obj, j, list);
    }
}
