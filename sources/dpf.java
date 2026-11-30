// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class dpf {
    public static final zof a = new zof();
    public static final bpf b = new bpf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) lqf.g(obj, j);
        if (list instanceof xof) {
            unmodifiableList = ((xof) list).zzd();
        } else {
            if (zof.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof upf) && (list instanceof iof)) {
                qmf qmfVar = (qmf) ((iof) list);
                boolean z = qmfVar.a;
                if (z && z) {
                    qmfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        lqf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
