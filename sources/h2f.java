// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class h2f {
    public static final r2f a = new r2f();
    public static final f3f b = new f3f();

    public abstract void a(vye vyeVar, vye vyeVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) sbf.l(obj, j);
        if (list instanceof m2f) {
            unmodifiableList = ((m2f) list).zze();
        } else {
            if (r2f.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof g7f) && (list instanceof s0f)) {
                s0f s0fVar = (s0f) list;
                if (s0fVar.zza()) {
                    s0fVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        sbf.d(j, obj, unmodifiableList);
    }
}
