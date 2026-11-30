// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class l8c extends yo {
    public final /* synthetic */ t8c c;

    public l8c(t8c t8cVar) {
        this.c = t8cVar;
    }

    @Override // yo
    public final int i(int i) {
        t8c t8cVar = this.c;
        r99 adapter = t8cVar.n.getAdapter();
        s8c s8cVar = t8cVar.s;
        if (adapter == s8cVar) {
            if ((s8cVar.d.get(i) instanceof Integer) || i >= s8cVar.x) {
                return s8cVar.w;
            }
            return 1;
        }
        p7b p7bVar = t8cVar.w;
        SparseArray sparseArray = p7bVar.s;
        if (i == p7bVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return p7bVar.e.a();
        }
        return 1;
    }
}
