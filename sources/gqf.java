// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class gqf {
    public static final cqf a = new cqf();
    public static final eqf b = new eqf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) orf.g(obj, j);
        if (list instanceof aqf) {
            unmodifiableList = ((aqf) list).zzd();
        } else {
            if (cqf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof xqf) && (list instanceof lpf)) {
                tnf tnfVar = (tnf) ((lpf) list);
                boolean z = tnfVar.a;
                if (z && z) {
                    tnfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        orf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
