// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class i4i {
    public static final s4i a = new s4i();
    public static final g5i b = new g5i();

    public abstract void a(w0i w0iVar, w0i w0iVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) rdi.l(obj, j);
        if (list instanceof n4i) {
            unmodifiableList = ((n4i) list).zze();
        } else {
            if (s4i.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof h9i) && (list instanceof u2i)) {
                u2i u2iVar = (u2i) list;
                if (u2iVar.zza()) {
                    u2iVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        rdi.d(j, obj, unmodifiableList);
    }
}
