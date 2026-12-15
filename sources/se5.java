// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se5 implements vd, o26 {
    public final /* synthetic */ ze5 a;

    public /* synthetic */ se5(ze5 ze5Var) {
        this.a = ze5Var;
    }

    @Override // o26
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        xf5 xf5Var = this.a.b;
        ze2 ze2Var = xf5Var.P2;
        k5 k5Var = xf5Var.j1;
        if (ze2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            TLObject X1 = z4 ? oj7.s1(k5Var.a).X1(Long.valueOf(inputPeer.user_id)) : inputPeer instanceof TLRPC.TL_inputPeerChat ? oj7.s1(k5Var.a).M0(Long.valueOf(inputPeer.chat_id)) : oj7.s1(k5Var.a).M0(Long.valueOf(inputPeer.channel_id));
            if (!xf5Var.P2.k()) {
                if (VoIPService.getSharedInstance() == null || !z) {
                    return;
                }
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                xf5Var.r2 = X1;
                return;
            }
            xf5Var.X0().k(0L, 37, X1, xf5Var.O2, null, null);
            if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                xf5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = inputPeer.channel_id;
            } else if (z4) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                xf5Var.q2 = tL_peerUser;
                tL_peerUser.user_id = inputPeer.user_id;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                xf5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = inputPeer.chat_id;
            }
            xf5Var.N2 = inputPeer;
            TLRPC.ChatFull N0 = oj7.s1(k5Var.a).N0(xf5Var.U0());
            if (N0 != null) {
                N0.groupcall_default_join_as = xf5Var.q2;
                boolean z5 = N0 instanceof TLRPC.TL_chatFull;
                int i = N0.flags;
                if (z5) {
                    N0.flags = i | 32768;
                } else {
                    N0.flags = i | 67108864;
                }
            }
            TL_phone.saveDefaultGroupCallJoinAs savedefaultgroupcalljoinas = new TL_phone.saveDefaultGroupCallJoinAs();
            savedefaultgroupcalljoinas.peer = oj7.l1(xf5Var.O2);
            savedefaultgroupcalljoinas.join_as = inputPeer;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(savedefaultgroupcalljoinas, new eh2((byte) 0));
            xf5Var.z1();
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ze5 ze5Var = this.a;
        xf5 xf5Var = ze5Var.b;
        ze2 ze2Var = xf5Var.P2;
        k5 k5Var = xf5Var.j1;
        if (ze2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull N0 = oj7.s1(i2).N0(xf5Var.U0());
            if (N0 != null) {
                N0.flags &= -2097153;
                N0.call = null;
                uv7.f(i3).k(uv7.x2, Long.valueOf(xf5Var.U0()), Long.valueOf(xf5Var.P2.b.id), Boolean.FALSE);
            }
            TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
            ze2 ze2Var2 = xf5Var.P2;
            discardgroupcall.call = ze2Var2.h(ze2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(discardgroupcall, new u75(ze5Var, (byte) 2));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        xf5Var.dismiss();
        uv7.e().k(uv7.w2, new Object[0]);
    }
}
