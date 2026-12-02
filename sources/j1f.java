// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
