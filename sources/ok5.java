// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_discardGroupCall;
import org.telegram.tlgen.TLMethod_phone_saveDefaultGroupCallJoinAs;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ok5 implements we, y86 {
    public final /* synthetic */ wk5 a;

    public /* synthetic */ ok5(wk5 wk5Var) {
        this.a = wk5Var;
    }

    @Override // y86
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        ul5 ul5Var = this.a.b;
        dh2 dh2Var = ul5Var.S2;
        k5 k5Var = ul5Var.m1;
        if (dh2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            TLObject b2 = z4 ? cq7.w1(k5Var.a).b2(Long.valueOf(inputPeer.user_id)) : inputPeer instanceof TLRPC.TL_inputPeerChat ? cq7.w1(k5Var.a).O0(Long.valueOf(inputPeer.chat_id)) : cq7.w1(k5Var.a).O0(Long.valueOf(inputPeer.channel_id));
            if (!ul5Var.S2.k()) {
                if (VoIPService.getSharedInstance() == null || !z) {
                    return;
                }
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                ul5Var.u2 = b2;
                return;
            }
            ul5Var.Y0().k(0L, 37, b2, ul5Var.R2, null, null);
            if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                ul5Var.t2 = tL_peerChannel;
                tL_peerChannel.channel_id = inputPeer.channel_id;
            } else if (z4) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                ul5Var.t2 = tL_peerUser;
                tL_peerUser.user_id = inputPeer.user_id;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                ul5Var.t2 = tL_peerChat;
                tL_peerChat.chat_id = inputPeer.chat_id;
            }
            ul5Var.Q2 = inputPeer;
            TLRPC.ChatFull P0 = cq7.w1(k5Var.a).P0(ul5Var.V0());
            if (P0 != null) {
                P0.groupcall_default_join_as = ul5Var.t2;
                boolean z5 = P0 instanceof TLRPC.TL_chatFull;
                int i = P0.flags;
                if (z5) {
                    P0.flags = i | 32768;
                } else {
                    P0.flags = i | 67108864;
                }
            }
            TLMethod_phone_saveDefaultGroupCallJoinAs tLMethod_phone_saveDefaultGroupCallJoinAs = new TLMethod_phone_saveDefaultGroupCallJoinAs();
            tLMethod_phone_saveDefaultGroupCallJoinAs.peer = cq7.p1(ul5Var.R2);
            tLMethod_phone_saveDefaultGroupCallJoinAs.join_as = inputPeer;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_saveDefaultGroupCallJoinAs, new jj2((byte) 0));
            ul5Var.A1();
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        wk5 wk5Var = this.a;
        ul5 ul5Var = wk5Var.b;
        dh2 dh2Var = ul5Var.S2;
        k5 k5Var = ul5Var.m1;
        if (dh2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull P0 = cq7.w1(i2).P0(ul5Var.V0());
            if (P0 != null) {
                P0.flags &= -2097153;
                P0.call = null;
                v28.f(i3).k(v28.x2, Long.valueOf(ul5Var.V0()), Long.valueOf(ul5Var.S2.b.id), Boolean.FALSE);
            }
            TLMethod_phone_discardGroupCall tLMethod_phone_discardGroupCall = new TLMethod_phone_discardGroupCall();
            dh2 dh2Var2 = ul5Var.S2;
            tLMethod_phone_discardGroupCall.call = dh2Var2.h(dh2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(tLMethod_phone_discardGroupCall, new qk5(wk5Var, (byte) 0));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        ul5Var.dismiss();
        v28.e().k(v28.w2, new Object[0]);
    }
}
