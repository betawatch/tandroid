// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class eja extends tm3 {
    public final /* synthetic */ fja n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eja(fja fjaVar, Context context, int i, ysb ysbVar) {
        super(i, ysbVar, context, true, true);
        this.n = fjaVar;
    }

    @Override // tm3, bc9
    public final void t(yc9 yc9Var, int i) {
        TLRPC.Chat chat;
        fj5 fj5Var = (fj5) yc9Var.a;
        ija ijaVar = this.n.L;
        TLRPC.User user = null;
        if (ijaVar.Y1 || ijaVar.Z1) {
            int i2 = ctb.eh;
            int i3 = ctb.Wg;
            aub.X(fj5Var.b, i2, null);
            fj5Var.I = i3;
            fj5Var.w.b(ctb.B5, i3, ctb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) ov6.d0(ijaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = fg7.s1(ijaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = fg7.s1(ijaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = fg7.s1(ijaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z = j == fj5Var.getDialogId();
        fj5Var.setTag(Long.valueOf(j));
        fj5Var.a(j, true, user != null ? ogc.k(user, true) : chat != null ? chat.title : "");
        boolean z2 = ijaVar.L1.h(j) >= 0;
        if (fj5Var.x) {
            fj5Var.w.a(z2, z);
        }
    }
}
