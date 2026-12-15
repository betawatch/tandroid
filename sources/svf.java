// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class svf {
    public static final ovf a = new ovf();
    public static final qvf b = new qvf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) axf.g(obj, j);
        if (list instanceof mvf) {
            unmodifiableList = ((mvf) list).zzd();
        } else {
            if (ovf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof jwf) && (list instanceof xuf)) {
                ftf ftfVar = (ftf) ((xuf) list);
                boolean z = ftfVar.a;
                if (z && z) {
                    ftfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        axf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
