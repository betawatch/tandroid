// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ovf {
    public static final kvf a = new kvf();
    public static final mvf b = new mvf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) wwf.g(obj, j);
        if (list instanceof ivf) {
            unmodifiableList = ((ivf) list).zzd();
        } else {
            if (kvf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof fwf) && (list instanceof tuf)) {
                btf btfVar = (btf) ((tuf) list);
                boolean z = btfVar.a;
                if (z && z) {
                    btfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        wwf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
