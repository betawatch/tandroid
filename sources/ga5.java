// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga5 implements fd, dy5 {
    public final /* synthetic */ na5 a;

    public /* synthetic */ ga5(na5 na5Var) {
        this.a = na5Var;
    }

    @Override // dy5
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        lb5 lb5Var = this.a.b;
        ed2 ed2Var = lb5Var.T2;
        k5 k5Var = lb5Var.n1;
        if (ed2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            TLObject X1 = z4 ? ef7.s1(k5Var.a).X1(Long.valueOf(inputPeer.user_id)) : inputPeer instanceof TLRPC.TL_inputPeerChat ? ef7.s1(k5Var.a).M0(Long.valueOf(inputPeer.chat_id)) : ef7.s1(k5Var.a).M0(Long.valueOf(inputPeer.channel_id));
            if (!lb5Var.T2.k()) {
                if (VoIPService.getSharedInstance() == null || !z) {
                    return;
                }
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                lb5Var.v2 = X1;
                return;
            }
            lb5Var.d1().k(0L, 37, X1, lb5Var.S2, null, null);
            if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                lb5Var.u2 = tL_peerChannel;
                tL_peerChannel.channel_id = inputPeer.channel_id;
            } else if (z4) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                lb5Var.u2 = tL_peerUser;
                tL_peerUser.user_id = inputPeer.user_id;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                lb5Var.u2 = tL_peerChat;
                tL_peerChat.chat_id = inputPeer.chat_id;
            }
            lb5Var.R2 = inputPeer;
            TLRPC.ChatFull N0 = ef7.s1(k5Var.a).N0(lb5Var.a1());
            if (N0 != null) {
                N0.groupcall_default_join_as = lb5Var.u2;
                boolean z5 = N0 instanceof TLRPC.TL_chatFull;
                int i = N0.flags;
                if (z5) {
                    N0.flags = i | 32768;
                } else {
                    N0.flags = i | 67108864;
                }
            }
            TL_phone.saveDefaultGroupCallJoinAs savedefaultgroupcalljoinas = new TL_phone.saveDefaultGroupCallJoinAs();
            savedefaultgroupcalljoinas.peer = ef7.l1(lb5Var.S2);
            savedefaultgroupcalljoinas.join_as = inputPeer;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(savedefaultgroupcalljoinas, new hf2((byte) 0));
            lb5Var.F1();
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        na5 na5Var = this.a;
        lb5 lb5Var = na5Var.b;
        ed2 ed2Var = lb5Var.T2;
        k5 k5Var = lb5Var.n1;
        if (ed2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull N0 = ef7.s1(i2).N0(lb5Var.a1());
            if (N0 != null) {
                N0.flags &= -2097153;
                N0.call = null;
                lq7.f(i3).k(lq7.v2, Long.valueOf(lb5Var.a1()), Long.valueOf(lb5Var.T2.b.id), Boolean.FALSE);
            }
            TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
            ed2 ed2Var2 = lb5Var.T2;
            discardgroupcall.call = ed2Var2.h(ed2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(discardgroupcall, new o35(na5Var, (byte) 2));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        lb5Var.dismiss();
        lq7.e().k(lq7.u2, new Object[0]);
    }
}
