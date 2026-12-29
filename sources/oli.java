// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oli extends sli {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sli
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) ani.g(obj2, j);
        int size = list.size();
        List list2 = (List) ani.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof mli ? new kli(size) : ((list2 instanceof jmi) && (list2 instanceof xki)) ? ((xki) list2).zzg(size) : new ArrayList(size);
            ani.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                ani.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof ymi) {
                ymi ymiVar = (ymi) list2;
                kli kliVar = new kli(ymiVar.size() + size);
                kliVar.addAll(kliVar.b.size(), ymiVar);
                ani.i(obj, j, kliVar);
                arrayList = kliVar;
            } else if ((list2 instanceof jmi) && (list2 instanceof xki)) {
                xki xkiVar = (xki) list2;
                if (!((fji) xkiVar).a) {
                    list2 = xkiVar.zzg(list2.size() + size);
                    ani.i(obj, j, list2);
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
        ani.i(obj, j, list);
    }
}
