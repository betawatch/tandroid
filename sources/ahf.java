// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ahf {
    public static final khf a = new khf();
    public static final yhf b = new yhf();

    public abstract void a(odf odfVar, odf odfVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) jqf.l(obj, j);
        if (list instanceof fhf) {
            unmodifiableList = ((fhf) list).zze();
        } else {
            if (khf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof ylf) && (list instanceof lff)) {
                lff lffVar = (lff) list;
                if (lffVar.zza()) {
                    lffVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        jqf.d(j, obj, unmodifiableList);
    }
}
