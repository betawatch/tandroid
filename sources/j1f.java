// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class j1f {
    public static final t1f a = new t1f();
    public static final h2f b = new h2f();

    public abstract void a(xxe xxeVar, xxe xxeVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) saf.l(obj, j);
        if (list instanceof o1f) {
            unmodifiableList = ((o1f) list).zze();
        } else {
            if (t1f.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof h6f) && (list instanceof uze)) {
                uze uzeVar = (uze) list;
                if (uzeVar.zza()) {
                    uzeVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        saf.d(j, obj, unmodifiableList);
    }
}
