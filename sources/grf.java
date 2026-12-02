// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class grf {
    public static final crf a = new crf();
    public static final erf b = new erf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) osf.g(obj, j);
        if (list instanceof arf) {
            unmodifiableList = ((arf) list).zzd();
        } else {
            if (crf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof xrf) && (list instanceof lqf)) {
                tof tofVar = (tof) ((lqf) list);
                boolean z = tofVar.a;
                if (z && z) {
                    tofVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        osf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
