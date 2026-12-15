// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class r6f {
    public static final b7f a = new b7f();
    public static final p7f b = new p7f();

    public abstract void a(f3f f3fVar, f3f f3fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) bgf.l(obj, j);
        if (list instanceof w6f) {
            unmodifiableList = ((w6f) list).zze();
        } else {
            if (b7f.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof qbf) && (list instanceof c5f)) {
                c5f c5fVar = (c5f) list;
                if (c5fVar.zza()) {
                    c5fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        bgf.d(j, obj, unmodifiableList);
    }
}
