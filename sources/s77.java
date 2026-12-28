// default package

import java.util.ArrayList;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class s77 implements Comparator {
    public final /* synthetic */ xo6 a;
    public final /* synthetic */ ArrayList b;

    public s77(xo6 xo6Var, ArrayList arrayList) {
        this.a = xo6Var;
        this.b = arrayList;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        TLObject tLObject = (TLObject) obj;
        TLObject tLObject2 = (TLObject) obj2;
        long j = tLObject instanceof qzc ? ((qzc) tLObject).id : -((tub) tLObject).id;
        long j2 = tLObject2 instanceof qzc ? ((qzc) tLObject2).id : -((tub) tLObject2).id;
        xo6 xo6Var = this.a;
        if (xo6Var.h(j) >= 0 && xo6Var.h(j2) >= 0) {
            return 0;
        }
        if (xo6Var.h(j) < 0) {
            if (xo6Var.h(j2) >= 0) {
                return 1;
            }
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(valueOf);
            int indexOf2 = arrayList.indexOf(Long.valueOf(j2));
            if (indexOf == -1) {
                return indexOf2 != -1 ? 1 : 0;
            }
            if (indexOf2 != -1) {
                if (indexOf >= indexOf2) {
                    return indexOf == indexOf2 ? 0 : 1;
                }
            } else if (indexOf2 != -1) {
                return 0;
            }
        }
        return -1;
    }
}
