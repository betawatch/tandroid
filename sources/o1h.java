// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class o1h extends e1h {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e1h
    public final void a(sxg sxgVar, sxg sxgVar2, long j) {
        ArrayList arrayList;
        List list = (List) nah.l(sxgVar2, j);
        int size = list.size();
        List list2 = (List) nah.l(sxgVar, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof j1h ? new u0h(size) : ((list2 instanceof d6h) && (list2 instanceof pzg)) ? ((pzg) list2).zza(size) : new ArrayList(size);
            nah.d(j, sxgVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                nah.d(j, sxgVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof y9h) {
                y9h y9hVar = (y9h) list2;
                u0h u0hVar = new u0h(y9hVar.a.size() + size);
                u0hVar.addAll(y9hVar);
                nah.d(j, sxgVar, u0hVar);
                arrayList = u0hVar;
            } else if ((list2 instanceof d6h) && (list2 instanceof pzg)) {
                pzg pzgVar = (pzg) list2;
                if (!pzgVar.zza()) {
                    list2 = pzgVar.zza(list2.size() + size);
                    nah.d(j, sxgVar, list2);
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
        nah.d(j, sxgVar, list);
    }
}
