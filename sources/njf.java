// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class njf {
    public static final xjf a = new xjf();
    public static final lkf b = new lkf();

    public abstract void a(bgf bgfVar, bgf bgfVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) wsf.l(obj, j);
        if (list instanceof sjf) {
            unmodifiableList = ((sjf) list).zze();
        } else {
            if (xjf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof lof) && (list instanceof yhf)) {
                yhf yhfVar = (yhf) list;
                if (yhfVar.zza()) {
                    yhfVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        wsf.d(j, obj, unmodifiableList);
    }
}
