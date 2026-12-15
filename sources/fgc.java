// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fgc extends vg9 {
    public final /* synthetic */ mgc a;

    public fgc(mgc mgcVar) {
        this.a = mgcVar;
    }

    @Override // vg9
    public final void a(RecyclerView recyclerView, int i) {
        vg9 vg9Var = this.a.E;
        if (vg9Var != null) {
            vg9Var.a(recyclerView, i);
        }
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        mgc mgcVar = this.a;
        lgc lgcVar = mgcVar.s;
        cgc cgcVar = mgcVar.n;
        vg9 vg9Var = mgcVar.E;
        if (vg9Var != null) {
            vg9Var.b(cgcVar, i, i2);
        }
        if (i2 <= 0 || cgcVar.getAdapter() != lgcVar || !mgcVar.K || lgcVar.r || lgcVar.s) {
            return;
        }
        if (mgcVar.r.M0() >= ((lgcVar.x + 1) - ((lgcVar.w + 1) * 10)) - 1) {
            mgc mgcVar2 = lgcVar.y;
            if (!mgcVar2.K || lgcVar.r || lgcVar.s) {
                return;
            }
            lgcVar.r = true;
            TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
            tL_messages_getOldFeaturedStickers.offset = lgcVar.n.size();
            tL_messages_getOldFeaturedStickers.limit = 40;
            ConnectionsManager.getInstance(mgcVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new vv9(lgcVar, (byte) 19));
        }
    }
}
