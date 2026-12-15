// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class t6f {
    public static final d7f a = new d7f();
    public static final r7f b = new r7f();

    public abstract void a(h3f h3fVar, h3f h3fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) dgf.l(obj, j);
        if (list instanceof y6f) {
            unmodifiableList = ((y6f) list).zze();
        } else {
            if (d7f.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof sbf) && (list instanceof e5f)) {
                e5f e5fVar = (e5f) list;
                if (e5fVar.zza()) {
                    e5fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        dgf.d(j, obj, unmodifiableList);
    }
}
