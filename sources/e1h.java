// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class e1h {
    public static final o1h a = new o1h();
    public static final c2h b = new c2h();

    public abstract void a(sxg sxgVar, sxg sxgVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) nah.l(obj, j);
        if (list instanceof j1h) {
            unmodifiableList = ((j1h) list).zze();
        } else {
            if (o1h.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof d6h) && (list instanceof pzg)) {
                pzg pzgVar = (pzg) list;
                if (pzgVar.zza()) {
                    pzgVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        nah.d(j, obj, unmodifiableList);
    }
}
