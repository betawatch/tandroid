// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class g2f {
    public static final q2f a = new q2f();
    public static final e3f b = new e3f();

    public abstract void a(uye uyeVar, uye uyeVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) rbf.l(obj, j);
        if (list instanceof l2f) {
            unmodifiableList = ((l2f) list).zze();
        } else {
            if (q2f.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof f7f) && (list instanceof r0f)) {
                r0f r0fVar = (r0f) list;
                if (r0fVar.zza()) {
                    r0fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        rbf.d(j, obj, unmodifiableList);
    }
}
