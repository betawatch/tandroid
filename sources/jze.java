// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jze extends zye {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zye
    public final void a(nve nveVar, nve nveVar2, long j) {
        ArrayList arrayList;
        List list = (List) j8f.l(nveVar2, j);
        int size = list.size();
        List list2 = (List) j8f.l(nveVar, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof eze ? new pye(size) : ((list2 instanceof y3f) && (list2 instanceof kxe)) ? ((kxe) list2).zza(size) : new ArrayList(size);
            j8f.d(j, nveVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                j8f.d(j, nveVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof u7f) {
                u7f u7fVar = (u7f) list2;
                pye pyeVar = new pye(u7fVar.a.size() + size);
                pyeVar.addAll(u7fVar);
                j8f.d(j, nveVar, pyeVar);
                arrayList = pyeVar;
            } else if ((list2 instanceof y3f) && (list2 instanceof kxe)) {
                kxe kxeVar = (kxe) list2;
                if (!kxeVar.zza()) {
                    list2 = kxeVar.zza(list2.size() + size);
                    j8f.d(j, nveVar, list2);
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
        j8f.d(j, nveVar, list);
    }
}
