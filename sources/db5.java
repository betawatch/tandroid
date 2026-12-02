// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class db5 implements ed, bz5 {
    public final /* synthetic */ kb5 a;

    public /* synthetic */ db5(kb5 kb5Var) {
        this.a = kb5Var;
    }

    @Override // bz5
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        jc5 jc5Var = this.a.b;
        yd2 yd2Var = jc5Var.P2;
        k5 k5Var = jc5Var.j1;
        if (yd2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            TLObject X1 = z4 ? fg7.s1(k5Var.a).X1(Long.valueOf(inputPeer.user_id)) : inputPeer instanceof TLRPC.TL_inputPeerChat ? fg7.s1(k5Var.a).M0(Long.valueOf(inputPeer.chat_id)) : fg7.s1(k5Var.a).M0(Long.valueOf(inputPeer.channel_id));
            if (!jc5Var.P2.k()) {
                if (VoIPService.getSharedInstance() == null || !z) {
                    return;
                }
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                jc5Var.r2 = X1;
                return;
            }
            jc5Var.X0().k(0L, 37, X1, jc5Var.O2, null, null);
            if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                jc5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = inputPeer.channel_id;
            } else if (z4) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                jc5Var.q2 = tL_peerUser;
                tL_peerUser.user_id = inputPeer.user_id;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                jc5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = inputPeer.chat_id;
            }
            jc5Var.N2 = inputPeer;
            TLRPC.ChatFull N0 = fg7.s1(k5Var.a).N0(jc5Var.U0());
            if (N0 != null) {
                N0.groupcall_default_join_as = jc5Var.q2;
                boolean z5 = N0 instanceof TLRPC.TL_chatFull;
                int i = N0.flags;
                if (z5) {
                    N0.flags = i | 32768;
                } else {
                    N0.flags = i | 67108864;
                }
            }
            TL_phone.saveDefaultGroupCallJoinAs savedefaultgroupcalljoinas = new TL_phone.saveDefaultGroupCallJoinAs();
            savedefaultgroupcalljoinas.peer = fg7.l1(jc5Var.O2);
            savedefaultgroupcalljoinas.join_as = inputPeer;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(savedefaultgroupcalljoinas, new ag2((byte) 0));
            jc5Var.z1();
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        kb5 kb5Var = this.a;
        jc5 jc5Var = kb5Var.b;
        yd2 yd2Var = jc5Var.P2;
        k5 k5Var = jc5Var.j1;
        if (yd2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull N0 = fg7.s1(i2).N0(jc5Var.U0());
            if (N0 != null) {
                N0.flags &= -2097153;
                N0.call = null;
                or7.f(i3).k(or7.v2, Long.valueOf(jc5Var.U0()), Long.valueOf(jc5Var.P2.b.id), Boolean.FALSE);
            }
            TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
            yd2 yd2Var2 = jc5Var.P2;
            discardgroupcall.call = yd2Var2.h(yd2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(discardgroupcall, new l45(kb5Var, (byte) 2));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        jc5Var.dismiss();
        or7.e().k(or7.u2, new Object[0]);
    }
}
