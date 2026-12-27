// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class cqh {
    public static final yph a = new yph();
    public static final aqh b = new aqh();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) krh.g(obj, j);
        if (list instanceof wph) {
            unmodifiableList = ((wph) list).zzd();
        } else {
            if (yph.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof tqh) && (list instanceof hph)) {
                onh onhVar = (onh) ((hph) list);
                boolean z = onhVar.a;
                if (z && z) {
                    onhVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        krh.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
