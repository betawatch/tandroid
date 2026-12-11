// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class ltf {
    public static final htf a = new htf();
    public static final jtf b = new jtf();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) tuf.g(obj, j);
        if (list instanceof ftf) {
            unmodifiableList = ((ftf) list).zzd();
        } else {
            if (htf.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof cuf) && (list instanceof qsf)) {
                yqf yqfVar = (yqf) ((qsf) list);
                boolean z = yqfVar.a;
                if (z && z) {
                    yqfVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        tuf.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
