// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tga extends yl3 {
    public final /* synthetic */ uga n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tga(uga ugaVar, Context context, int i, kqb kqbVar) {
        super(i, kqbVar, context, true, true);
        this.n = ugaVar;
    }

    @Override // yl3, r99
    public final void t(na9 na9Var, int i) {
        TLRPC.Chat chat;
        dh5 dh5Var = (dh5) na9Var.a;
        xga xgaVar = this.n.L;
        TLRPC.User user = null;
        if (xgaVar.c2 || xgaVar.d2) {
            int i2 = pqb.eh;
            int i3 = pqb.Wg;
            nrb.X(dh5Var.b, i2, null);
            dh5Var.I = i3;
            dh5Var.w.b(pqb.B5, i3, pqb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) ot6.d0(xgaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = ce7.s1(xgaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = ce7.s1(xgaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = ce7.s1(xgaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z = j == dh5Var.getDialogId();
        dh5Var.setTag(Long.valueOf(j));
        dh5Var.a(j, true, user != null ? cec.k(user, true) : chat != null ? chat.title : "");
        boolean z2 = xgaVar.P1.h(j) >= 0;
        if (dh5Var.x) {
            dh5Var.w.a(z2, z);
        }
    }
}
