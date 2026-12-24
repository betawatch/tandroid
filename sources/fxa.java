// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fxa extends zr3 {
    public final /* synthetic */ gxa n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fxa(gxa gxaVar, Context context, int i, h8c h8cVar) {
        super(i, h8cVar, context, true, true);
        this.n = gxaVar;
    }

    @Override // zr3, zo9
    public final void t(vp9 vp9Var, int i) {
        TLRPC.Chat chat;
        qs5 qs5Var = (qs5) vp9Var.a;
        jxa jxaVar = this.n.O;
        TLRPC.User user = null;
        if (jxaVar.b2 || jxaVar.c2) {
            int i2 = l8c.Wg;
            int i3 = l8c.Og;
            n9c.X(qs5Var.b, i2, null);
            qs5Var.L = i3;
            qs5Var.w.b(l8c.v5, i3, l8c.w5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) x57.e0(jxaVar.a).m1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = pq7.v1(jxaVar.a).a2(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = pq7.v1(jxaVar.a).N0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = pq7.v1(jxaVar.a).N0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z = j == qs5Var.getDialogId();
        qs5Var.setTag(Long.valueOf(j));
        qs5Var.a(j, true, user != null ? uwc.k(user, true) : chat != null ? chat.title : "");
        boolean z2 = jxaVar.O1.h(j) >= 0;
        if (qs5Var.x) {
            qs5Var.w.a(z2, z);
        }
    }
}
