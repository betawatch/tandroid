// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class qvf {
    public static final mvf a = new mvf();
    public static final ovf b = new ovf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) ywf.g(obj, j);
        if (list instanceof kvf) {
            unmodifiableList = ((kvf) list).zzd();
        } else {
            if (mvf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof hwf) && (list instanceof vuf)) {
                dtf dtfVar = (dtf) ((vuf) list);
                boolean z = dtfVar.a;
                if (z && z) {
                    dtfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        ywf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
