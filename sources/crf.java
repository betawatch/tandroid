// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class crf extends grf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // grf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) osf.g(obj2, j);
        int size = list.size();
        List list2 = (List) osf.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof arf ? new yqf(size) : ((list2 instanceof xrf) && (list2 instanceof lqf)) ? ((lqf) list2).zzg(size) : new ArrayList(size);
            osf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                osf.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof msf) {
                msf msfVar = (msf) list2;
                yqf yqfVar = new yqf(msfVar.size() + size);
                yqfVar.addAll(yqfVar.b.size(), msfVar);
                osf.i(obj, j, yqfVar);
                arrayList = yqfVar;
            } else if ((list2 instanceof xrf) && (list2 instanceof lqf)) {
                lqf lqfVar = (lqf) list2;
                if (!((tof) lqfVar).a) {
                    list2 = lqfVar.zzg(list2.size() + size);
                    osf.i(obj, j, list2);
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
        osf.i(obj, j, list);
    }
}
