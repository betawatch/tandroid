// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class spc extends zq {
    public final /* synthetic */ aqc c;

    public spc(aqc aqcVar) {
        this.c = aqcVar;
    }

    @Override // zq
    public final int i(int i) {
        aqc aqcVar = this.c;
        zn9 adapter = aqcVar.n.getAdapter();
        zpc zpcVar = aqcVar.s;
        if (adapter == zpcVar) {
            if ((zpcVar.d.get(i) instanceof Integer) || i >= zpcVar.x) {
                return zpcVar.w;
            }
            return 1;
        }
        qnb qnbVar = aqcVar.w;
        SparseArray sparseArray = qnbVar.s;
        if (i == qnbVar.H || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return qnbVar.e.a();
        }
        return 1;
    }
}
