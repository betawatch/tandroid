// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ubc extends fd9 {
    public final /* synthetic */ bcc a;

    public ubc(bcc bccVar) {
        this.a = bccVar;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        fd9 fd9Var = this.a.E;
        if (fd9Var != null) {
            fd9Var.a(recyclerView, i);
        }
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bcc bccVar = this.a;
        acc accVar = bccVar.s;
        rbc rbcVar = bccVar.n;
        fd9 fd9Var = bccVar.E;
        if (fd9Var != null) {
            fd9Var.b(rbcVar, i, i2);
        }
        if (i2 <= 0 || rbcVar.getAdapter() != accVar || !bccVar.K || accVar.r || accVar.s) {
            return;
        }
        if (bccVar.r.M0() >= ((accVar.x + 1) - ((accVar.w + 1) * 10)) - 1) {
            bcc bccVar2 = accVar.y;
            if (!bccVar2.K || accVar.r || accVar.s) {
                return;
            }
            accVar.r = true;
            TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
            tL_messages_getOldFeaturedStickers.offset = accVar.n.size();
            tL_messages_getOldFeaturedStickers.limit = 40;
            ConnectionsManager.getInstance(bccVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new iv9(accVar, (byte) 18));
        }
    }
}
