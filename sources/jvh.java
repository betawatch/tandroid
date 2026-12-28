// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jvh {
    public static bvh a(Object obj, Object obj2) {
        bvh bvhVar = (bvh) obj;
        bvh bvhVar2 = (bvh) obj2;
        if (!bvhVar2.isEmpty()) {
            if (!bvhVar.a) {
                if (bvhVar.isEmpty()) {
                    bvhVar = new bvh();
                } else {
                    bvh bvhVar3 = new bvh(bvhVar);
                    bvhVar3.a = true;
                    bvhVar = bvhVar3;
                }
            }
            bvhVar.c();
            if (!bvhVar2.isEmpty()) {
                bvhVar.putAll(bvhVar2);
            }
        }
        return bvhVar;
    }

    public static void b(Object obj, Object obj2) {
        bvh bvhVar = (bvh) obj;
        if (obj2 != null) {
            wte.g();
            return;
        }
        if (bvhVar.isEmpty()) {
            return;
        }
        Iterator it = bvhVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }
}
