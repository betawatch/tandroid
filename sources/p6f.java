// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class p6f {
    public static final z6f a = new z6f();
    public static final n7f b = new n7f();

    public abstract void a(d3f d3fVar, d3f d3fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) zff.l(obj, j);
        if (list instanceof u6f) {
            unmodifiableList = ((u6f) list).zze();
        } else {
            if (z6f.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof obf) && (list instanceof a5f)) {
                a5f a5fVar = (a5f) list;
                if (a5fVar.zza()) {
                    a5fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        zff.d(j, obj, unmodifiableList);
    }
}
