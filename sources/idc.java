// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class idc extends lp {
    public final /* synthetic */ qdc c;

    public idc(qdc qdcVar) {
        this.c = qdcVar;
    }

    @Override // lp
    public final int i(int i) {
        qdc qdcVar = this.c;
        yd9 adapter = qdcVar.n.getAdapter();
        pdc pdcVar = qdcVar.s;
        if (adapter == pdcVar) {
            if ((pdcVar.d.get(i) instanceof Integer) || i >= pdcVar.x) {
                return pdcVar.w;
            }
            return 1;
        }
        gcb gcbVar = qdcVar.w;
        SparseArray sparseArray = gcbVar.s;
        if (i == gcbVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return gcbVar.e.a();
        }
        return 1;
    }
}
