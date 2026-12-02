// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class abc extends xo {
    public final /* synthetic */ ibc c;

    public abc(ibc ibcVar) {
        this.c = ibcVar;
    }

    @Override // xo
    public final int i(int i) {
        ibc ibcVar = this.c;
        cc9 adapter = ibcVar.n.getAdapter();
        hbc hbcVar = ibcVar.s;
        if (adapter == hbcVar) {
            if ((hbcVar.d.get(i) instanceof Integer) || i >= hbcVar.x) {
                return hbcVar.w;
            }
            return 1;
        }
        bab babVar = ibcVar.w;
        SparseArray sparseArray = babVar.s;
        if (i == babVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return babVar.e.a();
        }
        return 1;
    }
}
