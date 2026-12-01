// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class i1f {
    public static final s1f a = new s1f();
    public static final g2f b = new g2f();

    public abstract void a(wxe wxeVar, wxe wxeVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) raf.l(obj, j);
        if (list instanceof n1f) {
            unmodifiableList = ((n1f) list).zze();
        } else {
            if (s1f.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof g6f) && (list instanceof tze)) {
                tze tzeVar = (tze) list;
                if (tzeVar.zza()) {
                    tzeVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        raf.d(j, obj, unmodifiableList);
    }
}
