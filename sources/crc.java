// default package

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getOldFeaturedStickers;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class crc extends lp9 {
    public final /* synthetic */ jrc a;

    public crc(jrc jrcVar) {
        this.a = jrcVar;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        lp9 lp9Var = this.a.H;
        if (lp9Var != null) {
            lp9Var.a(recyclerView, i);
        }
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jrc jrcVar = this.a;
        irc ircVar = jrcVar.s;
        zqc zqcVar = jrcVar.n;
        lp9 lp9Var = jrcVar.H;
        if (lp9Var != null) {
            lp9Var.b(zqcVar, i, i2);
        }
        if (i2 <= 0 || zqcVar.getAdapter() != ircVar || !jrcVar.N || ircVar.r || ircVar.s) {
            return;
        }
        if (jrcVar.r.M0() >= ((ircVar.x + 1) - ((ircVar.w + 1) * 10)) - 1) {
            jrc jrcVar2 = ircVar.y;
            if (!jrcVar2.N || ircVar.r || ircVar.s) {
                return;
            }
            ircVar.r = true;
            TLMethod_messages_getOldFeaturedStickers tLMethod_messages_getOldFeaturedStickers = new TLMethod_messages_getOldFeaturedStickers();
            tLMethod_messages_getOldFeaturedStickers.offset = ircVar.n.size();
            tLMethod_messages_getOldFeaturedStickers.limit = 40;
            ConnectionsManager.getInstance(jrcVar2.a).sendRequest(tLMethod_messages_getOldFeaturedStickers, new aka(ircVar, (byte) 17));
        }
    }
}
