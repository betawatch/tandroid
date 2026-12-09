// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jma extends un3 {
    public final /* synthetic */ kma n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jma(kma kmaVar, Context context, int i, iwb iwbVar) {
        super(i, iwbVar, context, true, true);
        this.n = kmaVar;
    }

    @Override // un3, mf9
    public final void t(ig9 ig9Var, int i) {
        TLRPC.Chat chat;
        sl5 sl5Var = (sl5) ig9Var.a;
        nma nmaVar = this.n.L;
        TLRPC.User user = null;
        if (nmaVar.Y1 || nmaVar.Z1) {
            int i2 = nwb.ch;
            int i3 = nwb.Ug;
            lxb.X(sl5Var.b, i2, null);
            sl5Var.I = i3;
            sl5Var.w.b(nwb.B5, i3, nwb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) dy6.d0(nmaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = xi7.s1(nmaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = xi7.s1(nmaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = xi7.s1(nmaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z = j == sl5Var.getDialogId();
        sl5Var.setTag(Long.valueOf(j));
        sl5Var.a(j, true, user != null ? bkc.k(user, true) : chat != null ? chat.title : "");
        boolean z2 = nmaVar.L1.h(j) >= 0;
        if (sl5Var.x) {
            sl5Var.w.a(z2, z);
        }
    }
}
