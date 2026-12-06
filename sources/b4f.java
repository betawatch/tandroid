// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class b4f {
    public static final l4f a = new l4f();
    public static final z4f b = new z4f();

    public abstract void a(p0f p0fVar, p0f p0fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) mdf.l(obj, j);
        if (list instanceof g4f) {
            unmodifiableList = ((g4f) list).zze();
        } else {
            if (l4f.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof a9f) && (list instanceof m2f)) {
                m2f m2fVar = (m2f) list;
                if (m2fVar.zza()) {
                    m2fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        mdf.d(j, obj, unmodifiableList);
    }
}
