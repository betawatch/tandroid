// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class rrh {
    public static final nrh a = new nrh();
    public static final prh b = new prh();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) zsh.g(obj, j);
        if (list instanceof lrh) {
            unmodifiableList = ((lrh) list).zzd();
        } else {
            if (nrh.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof ish) && (list instanceof wqh)) {
                dph dphVar = (dph) ((wqh) list);
                boolean z = dphVar.a;
                if (z && z) {
                    dphVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        zsh.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
