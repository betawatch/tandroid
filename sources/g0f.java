// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class g0f {
    public static final q0f a = new q0f();
    public static final e1f b = new e1f();

    public abstract void a(uwe uweVar, uwe uweVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) p9f.l(obj, j);
        if (list instanceof l0f) {
            unmodifiableList = ((l0f) list).zze();
        } else {
            if (q0f.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof e5f) && (list instanceof rye)) {
                rye ryeVar = (rye) list;
                if (ryeVar.zza()) {
                    ryeVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        p9f.d(j, obj, unmodifiableList);
    }
}
