// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sna extends go3 {
    public final /* synthetic */ tna n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sna(tna tnaVar, Context context, int i, cyb cybVar) {
        super(i, cybVar, context, true, true);
        this.n = tnaVar;
    }

    @Override // go3, lg9
    public final void t(hh9 hh9Var, int i) {
        TLRPC.Chat chat;
        rm5 rm5Var = (rm5) hh9Var.a;
        wna wnaVar = this.n.L;
        TLRPC.User user = null;
        if (wnaVar.Y1 || wnaVar.Z1) {
            int i2 = gyb.Wg;
            int i3 = gyb.Og;
            izb.X(rm5Var.b, i2, null);
            rm5Var.I = i3;
            rm5Var.w.b(gyb.v5, i3, gyb.w5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) sy6.d0(wnaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = oj7.s1(wnaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = oj7.s1(wnaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = oj7.s1(wnaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z = j == rm5Var.getDialogId();
        rm5Var.setTag(Long.valueOf(j));
        rm5Var.a(j, true, user != null ? wlc.k(user, true) : chat != null ? chat.title : "");
        boolean z2 = wnaVar.L1.h(j) >= 0;
        if (rm5Var.x) {
            rm5Var.w.a(z2, z);
        }
    }
}
