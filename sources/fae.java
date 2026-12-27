// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fae extends xq {
    public final /* synthetic */ nae c;

    public fae(nae naeVar) {
        this.c = naeVar;
    }

    @Override // xq
    public final int i(int i) {
        nae naeVar = this.c;
        to9 adapter = naeVar.n.getAdapter();
        mae maeVar = naeVar.s;
        if (adapter == maeVar) {
            if ((maeVar.d.get(i) instanceof Integer) || i >= maeVar.x) {
                return maeVar.w;
            }
            return 1;
        }
        iob iobVar = naeVar.w;
        SparseArray sparseArray = iobVar.s;
        if (i == iobVar.H || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return iobVar.e.a();
        }
        return 1;
    }
}
