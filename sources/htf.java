// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class htf extends ltf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ltf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) tuf.g(obj2, j);
        int size = list.size();
        List list2 = (List) tuf.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof ftf ? new dtf(size) : ((list2 instanceof cuf) && (list2 instanceof qsf)) ? ((qsf) list2).zzg(size) : new ArrayList(size);
            tuf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                tuf.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof ruf) {
                ruf rufVar = (ruf) list2;
                dtf dtfVar = new dtf(rufVar.size() + size);
                dtfVar.addAll(dtfVar.b.size(), rufVar);
                tuf.i(obj, j, dtfVar);
                arrayList = dtfVar;
            } else if ((list2 instanceof cuf) && (list2 instanceof qsf)) {
                qsf qsfVar = (qsf) list2;
                if (!((yqf) qsfVar).a) {
                    list2 = qsfVar.zzg(list2.size() + size);
                    tuf.i(obj, j, list2);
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
        tuf.i(obj, j, list);
    }
}
