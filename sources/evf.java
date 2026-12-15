// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class evf {
    public static final avf a = new avf();
    public static final cvf b = new cvf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) mwf.g(obj, j);
        if (list instanceof yuf) {
            unmodifiableList = ((yuf) list).zzd();
        } else {
            if (avf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof vvf) && (list instanceof juf)) {
                rsf rsfVar = (rsf) ((juf) list);
                boolean z = rsfVar.a;
                if (z && z) {
                    rsfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        mwf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
