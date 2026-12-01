// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fja extends sm3 {
    public final /* synthetic */ gja n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fja(gja gjaVar, Context context, int i, atb atbVar) {
        super(i, atbVar, context, true, true);
        this.n = gjaVar;
    }

    @Override // sm3, cc9
    public final void t(zc9 zc9Var, int i) {
        TLRPC.Chat chat;
        ej5 ej5Var = (ej5) zc9Var.a;
        jja jjaVar = this.n.L;
        TLRPC.User user = null;
        if (jjaVar.Y1 || jjaVar.Z1) {
            int i2 = etb.eh;
            int i3 = etb.Wg;
            cub.X(ej5Var.b, i2, null);
            ej5Var.I = i3;
            ej5Var.w.b(etb.B5, i3, etb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) nv6.d0(jjaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = fg7.s1(jjaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = fg7.s1(jjaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = fg7.s1(jjaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z = j == ej5Var.getDialogId();
        ej5Var.setTag(Long.valueOf(j));
        ej5Var.a(j, true, user != null ? rgc.k(user, true) : chat != null ? chat.title : "");
        boolean z2 = jjaVar.L1.h(j) >= 0;
        if (ej5Var.x) {
            ej5Var.w.a(z2, z);
        }
    }
}
