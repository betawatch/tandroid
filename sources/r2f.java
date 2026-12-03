// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class r2f extends h2f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h2f
    public final void a(vye vyeVar, vye vyeVar2, long j) {
        ArrayList arrayList;
        List list = (List) sbf.l(vyeVar2, j);
        int size = list.size();
        List list2 = (List) sbf.l(vyeVar, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof m2f ? new x1f(size) : ((list2 instanceof g7f) && (list2 instanceof s0f)) ? ((s0f) list2).zza(size) : new ArrayList(size);
            sbf.d(j, vyeVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                sbf.d(j, vyeVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof dbf) {
                dbf dbfVar = (dbf) list2;
                x1f x1fVar = new x1f(dbfVar.a.size() + size);
                x1fVar.addAll(dbfVar);
                sbf.d(j, vyeVar, x1fVar);
                arrayList = x1fVar;
            } else if ((list2 instanceof g7f) && (list2 instanceof s0f)) {
                s0f s0fVar = (s0f) list2;
                if (!s0fVar.zza()) {
                    list2 = s0fVar.zza(list2.size() + size);
                    sbf.d(j, vyeVar, list2);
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
        sbf.d(j, vyeVar, list);
    }
}
