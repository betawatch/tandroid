// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class egc extends yp {
    public final /* synthetic */ mgc c;

    public egc(mgc mgcVar) {
        this.c = mgcVar;
    }

    @Override // yp
    public final int i(int i) {
        mgc mgcVar = this.c;
        jg9 adapter = mgcVar.n.getAdapter();
        lgc lgcVar = mgcVar.s;
        if (adapter == lgcVar) {
            if ((lgcVar.d.get(i) instanceof Integer) || i >= lgcVar.x) {
                return lgcVar.w;
            }
            return 1;
        }
        yeb yebVar = mgcVar.w;
        SparseArray sparseArray = yebVar.s;
        if (i == yebVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return yebVar.e.a();
        }
        return 1;
    }
}
