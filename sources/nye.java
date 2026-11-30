// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class nye {
    public static final xye a = new xye();
    public static final lze b = new lze();

    public abstract void a(bve bveVar, bve bveVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) x7f.l(obj, j);
        if (list instanceof sye) {
            unmodifiableList = ((sye) list).zze();
        } else {
            if (xye.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof m3f) && (list instanceof ywe)) {
                ywe yweVar = (ywe) list;
                if (yweVar.zza()) {
                    yweVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        x7f.d(j, obj, unmodifiableList);
    }
}
