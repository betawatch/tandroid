// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class k8g {
    public static final g8g a = new g8g();
    public static final i8g b = new i8g();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) s9g.g(obj, j);
        if (list instanceof e8g) {
            unmodifiableList = ((e8g) list).zzd();
        } else {
            if (g8g.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof b9g) && (list instanceof p7g)) {
                x5g x5gVar = (x5g) ((p7g) list);
                boolean z = x5gVar.a;
                if (z && z) {
                    x5gVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        s9g.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
