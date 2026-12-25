// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getOldFeaturedStickers;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tpc extends lo9 {
    public final /* synthetic */ aqc a;

    public tpc(aqc aqcVar) {
        this.a = aqcVar;
    }

    @Override // lo9
    public final void a(RecyclerView recyclerView, int i) {
        lo9 lo9Var = this.a.H;
        if (lo9Var != null) {
            lo9Var.a(recyclerView, i);
        }
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        aqc aqcVar = this.a;
        zpc zpcVar = aqcVar.s;
        qpc qpcVar = aqcVar.n;
        lo9 lo9Var = aqcVar.H;
        if (lo9Var != null) {
            lo9Var.b(qpcVar, i, i2);
        }
        if (i2 <= 0 || qpcVar.getAdapter() != zpcVar || !aqcVar.N || zpcVar.r || zpcVar.s) {
            return;
        }
        if (aqcVar.r.M0() >= ((zpcVar.x + 1) - ((zpcVar.w + 1) * 10)) - 1) {
            aqc aqcVar2 = zpcVar.y;
            if (!aqcVar2.N || zpcVar.r || zpcVar.s) {
                return;
            }
            zpcVar.r = true;
            TLMethod_messages_getOldFeaturedStickers tLMethod_messages_getOldFeaturedStickers = new TLMethod_messages_getOldFeaturedStickers();
            tLMethod_messages_getOldFeaturedStickers.offset = zpcVar.n.size();
            tLMethod_messages_getOldFeaturedStickers.limit = 40;
            ConnectionsManager.getInstance(aqcVar2.a).sendRequest(tLMethod_messages_getOldFeaturedStickers, new aja(zpcVar, (byte) 17));
        }
    }
}
