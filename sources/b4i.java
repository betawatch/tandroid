// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class b4i {
    public static final l4i a = new l4i();
    public static final z4i b = new z4i();

    public abstract void a(p0i p0iVar, p0i p0iVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) ldi.l(obj, j);
        if (list instanceof g4i) {
            unmodifiableList = ((g4i) list).zze();
        } else {
            if (l4i.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof b9i) && (list instanceof n2i)) {
                n2i n2iVar = (n2i) list;
                if (n2iVar.zza()) {
                    n2iVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        ldi.d(j, obj, unmodifiableList);
    }
}
