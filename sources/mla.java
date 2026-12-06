// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mla extends rn3 {
    public final /* synthetic */ nla n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mla(nla nlaVar, Context context, int i, nvb nvbVar) {
        super(i, nvbVar, context, true, true);
        this.n = nlaVar;
    }

    @Override // rn3, ie9
    public final void t(ef9 ef9Var, int i) {
        TLRPC.Chat chat;
        ok5 ok5Var = (ok5) ef9Var.a;
        qla qlaVar = this.n.L;
        TLRPC.User user = null;
        if (qlaVar.Y1 || qlaVar.Z1) {
            int i2 = svb.ch;
            int i3 = svb.Ug;
            qwb.X(ok5Var.b, i2, null);
            ok5Var.I = i3;
            ok5Var.w.b(svb.B5, i3, svb.C5);
        }
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) yw6.d0(qlaVar.a).j1.get(i);
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = qh7.s1(qlaVar.a).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = qh7.s1(qlaVar.a).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = qh7.s1(qlaVar.a).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z = j == ok5Var.getDialogId();
        ok5Var.setTag(Long.valueOf(j));
        ok5Var.a(j, true, user != null ? ijc.k(user, true) : chat != null ? chat.title : "");
        boolean z2 = qlaVar.L1.h(j) >= 0;
        if (ok5Var.x) {
            ok5Var.w.a(z2, z);
        }
    }
}
