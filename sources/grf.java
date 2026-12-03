// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
