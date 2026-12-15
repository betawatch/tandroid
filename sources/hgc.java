// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hgc extends xg9 {
    public final /* synthetic */ ogc a;

    public hgc(ogc ogcVar) {
        this.a = ogcVar;
    }

    @Override // xg9
    public final void a(RecyclerView recyclerView, int i) {
        xg9 xg9Var = this.a.E;
        if (xg9Var != null) {
            xg9Var.a(recyclerView, i);
        }
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ogc ogcVar = this.a;
        ngc ngcVar = ogcVar.s;
        egc egcVar = ogcVar.n;
        xg9 xg9Var = ogcVar.E;
        if (xg9Var != null) {
            xg9Var.b(egcVar, i, i2);
        }
        if (i2 <= 0 || egcVar.getAdapter() != ngcVar || !ogcVar.K || ngcVar.r || ngcVar.s) {
            return;
        }
        if (ogcVar.r.M0() >= ((ngcVar.x + 1) - ((ngcVar.w + 1) * 10)) - 1) {
            ogc ogcVar2 = ngcVar.y;
            if (!ogcVar2.K || ngcVar.r || ngcVar.s) {
                return;
            }
            ngcVar.r = true;
            TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
            tL_messages_getOldFeaturedStickers.offset = ngcVar.n.size();
            tL_messages_getOldFeaturedStickers.limit = 40;
            ConnectionsManager.getInstance(ogcVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new xv9(ngcVar, (byte) 19));
        }
    }
}
