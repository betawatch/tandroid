// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ath {
    public static final kth a = new kth();
    public static final yth b = new yth();

    public abstract void a(oph ophVar, oph ophVar2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) k2i.l(obj, j);
        if (list instanceof fth) {
            unmodifiableList = ((fth) list).zze();
        } else {
            if (kth.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof ayh) && (list instanceof mrh)) {
                mrh mrhVar = (mrh) list;
                if (mrhVar.zza()) {
                    mrhVar.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        k2i.d(j, obj, unmodifiableList);
    }
}
