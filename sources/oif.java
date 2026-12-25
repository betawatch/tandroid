// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class oif extends eif {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // eif
    public final void a(sef sefVar, sef sefVar2, long j) {
        ArrayList arrayList;
        List list = (List) nrf.l(sefVar2, j);
        int size = list.size();
        List list2 = (List) nrf.l(sefVar, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof jif ? new uhf(size) : ((list2 instanceof dnf) && (list2 instanceof pgf)) ? ((pgf) list2).zza(size) : new ArrayList(size);
            nrf.d(j, sefVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                nrf.d(j, sefVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof yqf) {
                yqf yqfVar = (yqf) list2;
                uhf uhfVar = new uhf(yqfVar.a.size() + size);
                uhfVar.addAll(yqfVar);
                nrf.d(j, sefVar, uhfVar);
                arrayList = uhfVar;
            } else if ((list2 instanceof dnf) && (list2 instanceof pgf)) {
                pgf pgfVar = (pgf) list2;
                if (!pgfVar.zza()) {
                    list2 = pgfVar.zza(list2.size() + size);
                    nrf.d(j, sefVar, list2);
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
        nrf.d(j, sefVar, list);
    }
}
