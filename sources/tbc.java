// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tbc extends ed9 {
    public final /* synthetic */ acc a;

    public tbc(acc accVar) {
        this.a = accVar;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        ed9 ed9Var = this.a.E;
        if (ed9Var != null) {
            ed9Var.a(recyclerView, i);
        }
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        acc accVar = this.a;
        zbc zbcVar = accVar.s;
        qbc qbcVar = accVar.n;
        ed9 ed9Var = accVar.E;
        if (ed9Var != null) {
            ed9Var.b(qbcVar, i, i2);
        }
        if (i2 <= 0 || qbcVar.getAdapter() != zbcVar || !accVar.K || zbcVar.r || zbcVar.s) {
            return;
        }
        if (accVar.r.M0() >= ((zbcVar.x + 1) - ((zbcVar.w + 1) * 10)) - 1) {
            acc accVar2 = zbcVar.y;
            if (!accVar2.K || zbcVar.r || zbcVar.s) {
                return;
            }
            zbcVar.r = true;
            TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
            tL_messages_getOldFeaturedStickers.offset = zbcVar.n.size();
            tL_messages_getOldFeaturedStickers.limit = 40;
            ConnectionsManager.getInstance(accVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new hv9(zbcVar, (byte) 18));
        }
    }
}
