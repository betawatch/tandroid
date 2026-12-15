// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mna extends go3 {
    public final /* synthetic */ nna n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mna(nna nnaVar, Context context, int i, rxb rxbVar) {
        super(i, rxbVar, context, true, true);
        this.n = nnaVar;
    }

    @Override // go3, fg9
    public final void t(bh9 bh9Var, int i) {
        TLRPC.Chat chat;
        mm5 mm5Var = (mm5) bh9Var.a;
        qna qnaVar = this.n.L;
        TLRPC.User user = null;
        if (qnaVar.Y1 || qnaVar.Z1) {
            int i2 = vxb.Wg;
            int i3 = vxb.Og;
            xyb.X(mm5Var.b, i2, null);
            mm5Var.I = i3;
            mm5Var.w.b(vxb.v5, i3, vxb.w5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) my6.d0(qnaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = ij7.s1(qnaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = ij7.s1(qnaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = ij7.s1(qnaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z = j == mm5Var.getDialogId();
        mm5Var.setTag(Long.valueOf(j));
        mm5Var.a(j, true, user != null ? klc.k(user, true) : chat != null ? chat.title : "");
        boolean z2 = qnaVar.L1.h(j) >= 0;
        if (mm5Var.x) {
            mm5Var.w.a(z2, z);
        }
    }
}
