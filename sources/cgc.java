// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cgc extends yp {
    public final /* synthetic */ kgc c;

    public cgc(kgc kgcVar) {
        this.c = kgcVar;
    }

    @Override // yp
    public final int i(int i) {
        kgc kgcVar = this.c;
        ig9 adapter = kgcVar.n.getAdapter();
        jgc jgcVar = kgcVar.s;
        if (adapter == jgcVar) {
            if ((jgcVar.d.get(i) instanceof Integer) || i >= jgcVar.x) {
                return jgcVar.w;
            }
            return 1;
        }
        xeb xebVar = kgcVar.w;
        SparseArray sparseArray = xebVar.s;
        if (i == xebVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return xebVar.e.a();
        }
        return 1;
    }
}
