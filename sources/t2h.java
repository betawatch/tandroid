// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class t2h {
    public static final d3h a = new d3h();
    public static final r3h b = new r3h();

    public abstract void a(hzg hzgVar, hzg hzgVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) cch.l(obj, j);
        if (list instanceof y2h) {
            unmodifiableList = ((y2h) list).zze();
        } else {
            if (d3h.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof s7h) && (list instanceof e1h)) {
                e1h e1hVar = (e1h) list;
                if (e1hVar.zza()) {
                    e1hVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        cch.d(j, obj, unmodifiableList);
    }
}
