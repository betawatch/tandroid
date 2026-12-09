// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hec extends xp {
    public final /* synthetic */ pec c;

    public hec(pec pecVar) {
        this.c = pecVar;
    }

    @Override // xp
    public final int i(int i) {
        pec pecVar = this.c;
        mf9 adapter = pecVar.n.getAdapter();
        oec oecVar = pecVar.s;
        if (adapter == oecVar) {
            if ((oecVar.d.get(i) instanceof Integer) || i >= oecVar.x) {
                return oecVar.w;
            }
            return 1;
        }
        mdb mdbVar = pecVar.w;
        SparseArray sparseArray = mdbVar.s;
        if (i == mdbVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return mdbVar.e.a();
        }
        return 1;
    }
}
