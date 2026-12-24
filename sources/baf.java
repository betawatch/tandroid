// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class baf {
    public static final laf a = new laf();
    public static final zaf b = new zaf();

    public abstract void a(p6f p6fVar, p6f p6fVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) ljf.l(obj, j);
        if (list instanceof gaf) {
            unmodifiableList = ((gaf) list).zze();
        } else {
            if (laf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof aff) && (list instanceof m8f)) {
                m8f m8fVar = (m8f) list;
                if (m8fVar.zza()) {
                    m8fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        ljf.d(j, obj, unmodifiableList);
    }
}
