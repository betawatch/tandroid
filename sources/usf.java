// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class usf {
    public static final qsf a = new qsf();
    public static final ssf b = new ssf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) cuf.g(obj, j);
        if (list instanceof osf) {
            unmodifiableList = ((osf) list).zzd();
        } else {
            if (qsf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof ltf) && (list instanceof zrf)) {
                hqf hqfVar = (hqf) ((zrf) list);
                boolean z = hqfVar.a;
                if (z && z) {
                    hqfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        cuf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
