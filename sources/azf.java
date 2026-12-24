// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class azf {
    public static final wyf a = new wyf();
    public static final yyf b = new yyf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) i0g.g(obj, j);
        if (list instanceof uyf) {
            unmodifiableList = ((uyf) list).zzd();
        } else {
            if (wyf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof rzf) && (list instanceof fyf)) {
                nwf nwfVar = (nwf) ((fyf) list);
                boolean z = nwfVar.a;
                if (z && z) {
                    nwfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        i0g.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
