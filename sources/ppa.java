// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ppa extends ho3 {
    public final /* synthetic */ qpa n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ppa(qpa qpaVar, Context context, int i, k0c k0cVar) {
        super(i, k0cVar, context, true, true);
        this.n = qpaVar;
    }

    @Override // ho3, gi9
    public final void t(cj9 cj9Var, int i) {
        TLRPC.Chat chat;
        cn5 cn5Var = (cn5) cj9Var.a;
        tpa tpaVar = this.n.L;
        TLRPC.User user = null;
        if (tpaVar.Y1 || tpaVar.Z1) {
            int i2 = p0c.Wg;
            int i3 = p0c.Og;
            r1c.X(cn5Var.b, i2, null);
            cn5Var.I = i3;
            cn5Var.w.b(p0c.v5, i3, p0c.w5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) uz6.e0(tpaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = pk7.u1(tpaVar.a).Z1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = pk7.u1(tpaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = pk7.u1(tpaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z = j == cn5Var.getDialogId();
        cn5Var.setTag(Long.valueOf(j));
        cn5Var.a(j, true, user != null ? moc.k(user, true) : chat != null ? chat.title : "");
        boolean z2 = tpaVar.L1.h(j) >= 0;
        if (cn5Var.x) {
            cn5Var.w.a(z2, z);
        }
    }
}
