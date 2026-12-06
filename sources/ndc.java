// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ndc extends qp {
    public final /* synthetic */ vdc c;

    public ndc(vdc vdcVar) {
        this.c = vdcVar;
    }

    @Override // qp
    public final int i(int i) {
        vdc vdcVar = this.c;
        ie9 adapter = vdcVar.n.getAdapter();
        udc udcVar = vdcVar.s;
        if (adapter == udcVar) {
            if ((udcVar.d.get(i) instanceof Integer) || i >= udcVar.x) {
                return udcVar.w;
            }
            return 1;
        }
        pcb pcbVar = vdcVar.w;
        SparseArray sparseArray = pcbVar.s;
        if (i == pcbVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return pcbVar.e.a();
        }
        return 1;
    }
}
