// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m8c extends da9 {
    public final /* synthetic */ t8c a;

    public m8c(t8c t8cVar) {
        this.a = t8cVar;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        da9 da9Var = this.a.E;
        if (da9Var != null) {
            da9Var.a(recyclerView, i);
        }
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        t8c t8cVar = this.a;
        s8c s8cVar = t8cVar.s;
        j8c j8cVar = t8cVar.n;
        da9 da9Var = t8cVar.E;
        if (da9Var != null) {
            da9Var.b(j8cVar, i, i2);
        }
        if (i2 <= 0 || j8cVar.getAdapter() != s8cVar || !t8cVar.K || s8cVar.r || s8cVar.s) {
            return;
        }
        if (t8cVar.r.M0() >= ((s8cVar.x + 1) - ((s8cVar.w + 1) * 10)) - 1) {
            t8c t8cVar2 = s8cVar.y;
            if (!t8cVar2.K || s8cVar.r || s8cVar.s) {
                return;
            }
            s8cVar.r = true;
            TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
            tL_messages_getOldFeaturedStickers.offset = s8cVar.n.size();
            tL_messages_getOldFeaturedStickers.limit = 40;
            ConnectionsManager.getInstance(t8cVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new is9(s8cVar, (byte) 18));
        }
    }
}
