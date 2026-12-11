// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cec extends xp {
    public final /* synthetic */ kec c;

    public cec(kec kecVar) {
        this.c = kecVar;
    }

    @Override // xp
    public final int i(int i) {
        kec kecVar = this.c;
        df9 adapter = kecVar.n.getAdapter();
        jec jecVar = kecVar.s;
        if (adapter == jecVar) {
            if ((jecVar.d.get(i) instanceof Integer) || i >= jecVar.x) {
                return jecVar.w;
            }
            return 1;
        }
        hdb hdbVar = kecVar.w;
        SparseArray sparseArray = hdbVar.s;
        if (i == hdbVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return hdbVar.e.a();
        }
        return 1;
    }
}
