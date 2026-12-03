// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sbc extends kp {
    public final /* synthetic */ acc c;

    public sbc(acc accVar) {
        this.c = accVar;
    }

    @Override // kp
    public final int i(int i) {
        acc accVar = this.c;
        rc9 adapter = accVar.n.getAdapter();
        zbc zbcVar = accVar.s;
        if (adapter == zbcVar) {
            if ((zbcVar.d.get(i) instanceof Integer) || i >= zbcVar.x) {
                return zbcVar.w;
            }
            return 1;
        }
        tab tabVar = accVar.w;
        SparseArray sparseArray = tabVar.s;
        if (i == tabVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return tabVar.e.a();
        }
        return 1;
    }
}
