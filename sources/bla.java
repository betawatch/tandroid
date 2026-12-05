// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bla extends ln3 {
    public final /* synthetic */ cla n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bla(cla claVar, Context context, int i, hvb hvbVar) {
        super(i, hvbVar, context, true, true);
        this.n = claVar;
    }

    @Override // ln3, yd9
    public final void t(ue9 ue9Var, int i) {
        TLRPC.Chat chat;
        ik5 ik5Var = (ik5) ue9Var.a;
        fla flaVar = this.n.L;
        TLRPC.User user = null;
        if (flaVar.Y1 || flaVar.Z1) {
            int i2 = lvb.eh;
            int i3 = lvb.Wg;
            jwb.X(ik5Var.b, i2, null);
            ik5Var.I = i3;
            ik5Var.w.b(lvb.B5, i3, lvb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) sw6.d0(flaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = kh7.s1(flaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = kh7.s1(flaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = kh7.s1(flaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z = j == ik5Var.getDialogId();
        ik5Var.setTag(Long.valueOf(j));
        ik5Var.a(j, true, user != null ? bjc.k(user, true) : chat != null ? chat.title : "");
        boolean z2 = flaVar.L1.h(j) >= 0;
        if (ik5Var.x) {
            ik5Var.w.a(z2, z);
        }
    }
}
