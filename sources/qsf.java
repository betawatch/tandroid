// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qsf extends usf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // usf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) cuf.g(obj2, j);
        int size = list.size();
        List list2 = (List) cuf.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof osf ? new msf(size) : ((list2 instanceof ltf) && (list2 instanceof zrf)) ? ((zrf) list2).zzg(size) : new ArrayList(size);
            cuf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                cuf.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof auf) {
                auf aufVar = (auf) list2;
                msf msfVar = new msf(aufVar.size() + size);
                msfVar.addAll(msfVar.b.size(), aufVar);
                cuf.i(obj, j, msfVar);
                arrayList = msfVar;
            } else if ((list2 instanceof ltf) && (list2 instanceof zrf)) {
                zrf zrfVar = (zrf) list2;
                if (!((hqf) zrfVar).a) {
                    list2 = zrfVar.zzg(list2.size() + size);
                    cuf.i(obj, j, list2);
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
        cuf.i(obj, j, list);
    }
}
