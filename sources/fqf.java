// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class fqf {
    public static final bqf a = new bqf();
    public static final dqf b = new dqf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) nrf.g(obj, j);
        if (list instanceof zpf) {
            unmodifiableList = ((zpf) list).zzd();
        } else {
            if (bqf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof wqf) && (list instanceof kpf)) {
                snf snfVar = (snf) ((kpf) list);
                boolean z = snfVar.a;
                if (z && z) {
                    snfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        nrf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
