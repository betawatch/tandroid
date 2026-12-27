// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nrh extends rrh {
    public static final Class c = DesugarCollections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rrh
    public final void b(long j, Object obj, Object obj2) {
        ArrayList arrayList;
        List list = (List) zsh.g(obj2, j);
        int size = list.size();
        List list2 = (List) zsh.g(obj, j);
        if (list2.isEmpty()) {
            list2 = list2 instanceof lrh ? new jrh(size) : ((list2 instanceof ish) && (list2 instanceof wqh)) ? ((wqh) list2).zzg(size) : new ArrayList(size);
            zsh.i(obj, j, list2);
        } else {
            if (c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList2 = new ArrayList(list2.size() + size);
                arrayList2.addAll(list2);
                zsh.i(obj, j, arrayList2);
                arrayList = arrayList2;
            } else if (list2 instanceof xsh) {
                xsh xshVar = (xsh) list2;
                jrh jrhVar = new jrh(xshVar.size() + size);
                jrhVar.addAll(jrhVar.b.size(), xshVar);
                zsh.i(obj, j, jrhVar);
                arrayList = jrhVar;
            } else if ((list2 instanceof ish) && (list2 instanceof wqh)) {
                wqh wqhVar = (wqh) list2;
                if (!((dph) wqhVar).a) {
                    list2 = wqhVar.zzg(list2.size() + size);
                    zsh.i(obj, j, list2);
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
        zsh.i(obj, j, list);
    }
}
