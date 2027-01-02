// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class l4i extends b4i {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b4i
    public final void a(p0i p0iVar, p0i p0iVar2, long j) {
        ArrayList arrayList;
        List list = (List) ldi.l(p0iVar2, j);
        int size = list.size();
        List list2 = (List) ldi.l(p0iVar, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof g4i ? new r3i(size) : ((list2 instanceof b9i) && (list2 instanceof n2i)) ? ((n2i) list2).zza(size) : new ArrayList(size);
            ldi.d(j, p0iVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                ldi.d(j, p0iVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof wci) {
                wci wciVar = (wci) list2;
                r3i r3iVar = new r3i(wciVar.a.size() + size);
                r3iVar.addAll(wciVar);
                ldi.d(j, p0iVar, r3iVar);
                arrayList = r3iVar;
            } else if ((list2 instanceof b9i) && (list2 instanceof n2i)) {
                n2i n2iVar = (n2i) list2;
                if (!n2iVar.zza()) {
                    list2 = n2iVar.zza(list2.size() + size);
                    ldi.d(j, p0iVar, list2);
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
        ldi.d(j, p0iVar, list);
    }
}
