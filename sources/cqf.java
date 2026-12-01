// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class cqf extends gqf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gqf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) orf.g(obj2, j);
        int size = list.size();
        List list2 = (List) orf.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof aqf ? new ypf(size) : ((list2 instanceof xqf) && (list2 instanceof lpf)) ? ((lpf) list2).zzg(size) : new ArrayList(size);
            orf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                orf.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof mrf) {
                mrf mrfVar = (mrf) list2;
                ypf ypfVar = new ypf(mrfVar.size() + size);
                ypfVar.addAll(ypfVar.b.size(), mrfVar);
                orf.i(obj, j, ypfVar);
                arrayList = ypfVar;
            } else if ((list2 instanceof xqf) && (list2 instanceof lpf)) {
                lpf lpfVar = (lpf) list2;
                if (!((tnf) lpfVar).a) {
                    list2 = lpfVar.zzg(list2.size() + size);
                    orf.i(obj, j, list2);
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
        orf.i(obj, j, list);
    }
}
