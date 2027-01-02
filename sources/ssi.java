// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ssi extends wsi {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wsi
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) eui.g(obj2, j);
        int size = list.size();
        List list2 = (List) eui.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof qsi ? new osi(size) : ((list2 instanceof nti) && (list2 instanceof bsi)) ? ((bsi) list2).zzg(size) : new ArrayList(size);
            eui.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                eui.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof cui) {
                cui cuiVar = (cui) list2;
                osi osiVar = new osi(cuiVar.size() + size);
                osiVar.addAll(osiVar.b.size(), cuiVar);
                eui.i(obj, j, osiVar);
                arrayList = osiVar;
            } else if ((list2 instanceof nti) && (list2 instanceof bsi)) {
                bsi bsiVar = (bsi) list2;
                if (!((jqi) bsiVar).a) {
                    list2 = bsiVar.zzg(list2.size() + size);
                    eui.i(obj, j, list2);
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
        eui.i(obj, j, list);
    }
}
