// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ttf {
    public static final ptf a = new ptf();
    public static final rtf b = new rtf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) bvf.g(obj, j);
        if (list instanceof ntf) {
            unmodifiableList = ((ntf) list).zzd();
        } else {
            if (ptf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof kuf) && (list instanceof ysf)) {
                grf grfVar = (grf) ((ysf) list);
                boolean z = grfVar.a;
                if (z && z) {
                    grfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        bvf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
