// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class m4f {
    public static final w4f a = new w4f();
    public static final k5f b = new k5f();

    public abstract void a(a1f a1fVar, a1f a1fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) xdf.l(obj, j);
        if (list instanceof r4f) {
            unmodifiableList = ((r4f) list).zze();
        } else {
            if (w4f.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof l9f) && (list instanceof x2f)) {
                x2f x2fVar = (x2f) list;
                if (x2fVar.zza()) {
                    x2fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        xdf.d(j, obj, unmodifiableList);
    }
}
