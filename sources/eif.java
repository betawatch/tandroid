// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class eif {
    public static final oif a = new oif();
    public static final cjf b = new cjf();

    public abstract void a(sef sefVar, sef sefVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) nrf.l(obj, j);
        if (list instanceof jif) {
            unmodifiableList = ((jif) list).zze();
        } else {
            if (oif.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof dnf) && (list instanceof pgf)) {
                pgf pgfVar = (pgf) list;
                if (pgfVar.zza()) {
                    pgfVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        nrf.d(j, obj, unmodifiableList);
    }
}
