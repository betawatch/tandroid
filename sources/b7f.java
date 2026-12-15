// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b7f extends r6f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r6f
    public final void a(f3f f3fVar, f3f f3fVar2, long j) {
        ArrayList arrayList;
        List list = (List) bgf.l(f3fVar2, j);
        int size = list.size();
        List list2 = (List) bgf.l(f3fVar, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof w6f ? new h6f(size) : ((list2 instanceof qbf) && (list2 instanceof c5f)) ? ((c5f) list2).zza(size) : new ArrayList(size);
            bgf.d(j, f3fVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                bgf.d(j, f3fVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof mff) {
                mff mffVar = (mff) list2;
                h6f h6fVar = new h6f(mffVar.a.size() + size);
                h6fVar.addAll(mffVar);
                bgf.d(j, f3fVar, h6fVar);
                arrayList = h6fVar;
            } else if ((list2 instanceof qbf) && (list2 instanceof c5f)) {
                c5f c5fVar = (c5f) list2;
                if (!c5fVar.zza()) {
                    list2 = c5fVar.zza(list2.size() + size);
                    bgf.d(j, f3fVar, list2);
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
        bgf.d(j, f3fVar, list);
    }
}
