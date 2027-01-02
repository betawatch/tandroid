// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class c1h extends zzg {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zzg
    public final void b(dwg dwgVar, dwg dwgVar2, long j) {
        ArrayList arrayList;
        List list = (List) zch.l(j, dwgVar2);
        int size = list.size();
        List list2 = (List) zch.l(j, dwgVar);
        if (list2.isEmpty()) {
            list2 = list2 instanceof vzg ? new lzg(size) : new ArrayList(size);
            zch.d(j, dwgVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                arrayList = arrayList2;
            } else if (list2 instanceof jch) {
                jch jchVar = (jch) list2;
                lzg lzgVar = new lzg(jchVar.a.size() + size);
                lzgVar.addAll(jchVar);
                arrayList = lzgVar;
            }
            zch.d(j, dwgVar, arrayList);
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
        zch.d(j, dwgVar, list);
    }
}
