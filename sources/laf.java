// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class laf extends baf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // baf
    public final void a(p6f p6fVar, p6f p6fVar2, long j) {
        ArrayList arrayList;
        List list = (List) ljf.l(p6fVar2, j);
        int size = list.size();
        List list2 = (List) ljf.l(p6fVar, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof gaf ? new r9f(size) : ((list2 instanceof aff) && (list2 instanceof m8f)) ? ((m8f) list2).zza(size) : new ArrayList(size);
            ljf.d(j, p6fVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                ljf.d(j, p6fVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof wif) {
                wif wifVar = (wif) list2;
                r9f r9fVar = new r9f(wifVar.a.size() + size);
                r9fVar.addAll(wifVar);
                ljf.d(j, p6fVar, r9fVar);
                arrayList = r9fVar;
            } else if ((list2 instanceof aff) && (list2 instanceof m8f)) {
                m8f m8fVar = (m8f) list2;
                if (!m8fVar.zza()) {
                    list2 = m8fVar.zza(list2.size() + size);
                    ljf.d(j, p6fVar, list2);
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
        ljf.d(j, p6fVar, list);
    }
}
