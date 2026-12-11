// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cma extends tn3 {
    public final /* synthetic */ dma n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cma(dma dmaVar, Context context, int i, ewb ewbVar) {
        super(i, ewbVar, context, true, true);
        this.n = dmaVar;
    }

    @Override // tn3, df9
    public final void t(zf9 zf9Var, int i) {
        TLRPC.Chat chat;
        rl5 rl5Var = (rl5) zf9Var.a;
        gma gmaVar = this.n.L;
        TLRPC.User user = null;
        if (gmaVar.Y1 || gmaVar.Z1) {
            int i2 = jwb.ch;
            int i3 = jwb.Ug;
            hxb.X(rl5Var.b, i2, null);
            rl5Var.I = i3;
            rl5Var.w.b(jwb.B5, i3, jwb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) rx6.d0(gmaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = li7.s1(gmaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = li7.s1(gmaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = li7.s1(gmaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z = j == rl5Var.getDialogId();
        rl5Var.setTag(Long.valueOf(j));
        rl5Var.a(j, true, user != null ? rjc.k(user, true) : chat != null ? chat.title : "");
        boolean z2 = gmaVar.L1.h(j) >= 0;
        if (rl5Var.x) {
            rl5Var.w.a(z2, z);
        }
    }
}
