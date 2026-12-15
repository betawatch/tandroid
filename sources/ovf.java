// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ovf extends svf {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // svf
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) axf.g(obj2, j);
        int size = list.size();
        List list2 = (List) axf.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof mvf ? new kvf(size) : ((list2 instanceof jwf) && (list2 instanceof xuf)) ? ((xuf) list2).zzg(size) : new ArrayList(size);
            axf.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                axf.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof ywf) {
                ywf ywfVar = (ywf) list2;
                kvf kvfVar = new kvf(ywfVar.size() + size);
                kvfVar.addAll(kvfVar.b.size(), ywfVar);
                axf.i(obj, j, kvfVar);
                arrayList = kvfVar;
            } else if ((list2 instanceof jwf) && (list2 instanceof xuf)) {
                xuf xufVar = (xuf) list2;
                if (!((ftf) xufVar).a) {
                    list2 = xufVar.zzg(list2.size() + size);
                    axf.i(obj, j, list2);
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
        axf.i(obj, j, list);
    }
}
