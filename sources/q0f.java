// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class q0f extends g0f {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // g0f
    public final void a(uwe uweVar, uwe uweVar2, long j) {
        ArrayList arrayList;
        List list = (List) p9f.l(uweVar2, j);
        int size = list.size();
        List list2 = (List) p9f.l(uweVar, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof l0f ? new wze(size) : ((list2 instanceof e5f) && (list2 instanceof rye)) ? ((rye) list2).zza(size) : new ArrayList(size);
            p9f.d(j, uweVar, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                p9f.d(j, uweVar, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof a9f) {
                a9f a9fVar = (a9f) list2;
                wze wzeVar = new wze(a9fVar.a.size() + size);
                wzeVar.addAll(a9fVar);
                p9f.d(j, uweVar, wzeVar);
                arrayList = wzeVar;
            } else if ((list2 instanceof e5f) && (list2 instanceof rye)) {
                rye ryeVar = (rye) list2;
                if (!ryeVar.zza()) {
                    list2 = ryeVar.zza(list2.size() + size);
                    p9f.d(j, uweVar, list2);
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
        p9f.d(j, uweVar, list);
    }
}
