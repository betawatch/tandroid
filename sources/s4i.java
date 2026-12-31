// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class s4i extends i4i {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i4i
    public final void a(w0i w0iVar, w0i w0iVar2, long j) {
        ArrayList arrayList;
        List list = (List) rdi.l(w0iVar2, j);
        int size = list.size();
        List list2 = (List) rdi.l(w0iVar, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof n4i ? new y3i(size) : ((list2 instanceof h9i) && (list2 instanceof u2i)) ? ((u2i) list2).zza(size) : new ArrayList(size);
            rdi.d(j, w0iVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                rdi.d(j, w0iVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof cdi) {
                cdi cdiVar = (cdi) list2;
                y3i y3iVar = new y3i(cdiVar.a.size() + size);
                y3iVar.addAll(cdiVar);
                rdi.d(j, w0iVar, y3iVar);
                arrayList = y3iVar;
            } else if ((list2 instanceof h9i) && (list2 instanceof u2i)) {
                u2i u2iVar = (u2i) list2;
                if (!u2iVar.zza()) {
                    list2 = u2iVar.zza(list2.size() + size);
                    rdi.d(j, w0iVar, list2);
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
        rdi.d(j, w0iVar, list);
    }
}
