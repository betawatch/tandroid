// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk5 implements ve, r86 {
    public final /* synthetic */ pk5 a;

    public /* synthetic */ hk5(pk5 pk5Var) {
        this.a = pk5Var;
    }

    @Override // r86
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        nl5 nl5Var = this.a.b;
        vg2 vg2Var = nl5Var.S2;
        k5 k5Var = nl5Var.m1;
        if (vg2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            TLObject b2 = z4 ? wp7.w1(k5Var.a).b2(Long.valueOf(inputPeer.user_id)) : inputPeer instanceof TLRPC.TL_inputPeerChat ? wp7.w1(k5Var.a).O0(Long.valueOf(inputPeer.chat_id)) : wp7.w1(k5Var.a).O0(Long.valueOf(inputPeer.channel_id));
            if (!nl5Var.S2.k()) {
                if (VoIPService.getSharedInstance() == null || !z) {
                    return;
                }
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                nl5Var.u2 = b2;
                return;
            }
            nl5Var.Y0().k(0L, 37, b2, nl5Var.R2, null, null);
            if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                nl5Var.t2 = tL_peerChannel;
                tL_peerChannel.channel_id = inputPeer.channel_id;
            } else if (z4) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                nl5Var.t2 = tL_peerUser;
                tL_peerUser.user_id = inputPeer.user_id;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                nl5Var.t2 = tL_peerChat;
                tL_peerChat.chat_id = inputPeer.chat_id;
            }
            nl5Var.Q2 = inputPeer;
            TLRPC.ChatFull P0 = wp7.w1(k5Var.a).P0(nl5Var.V0());
            if (P0 != null) {
                P0.groupcall_default_join_as = nl5Var.t2;
                boolean z5 = P0 instanceof TLRPC.TL_chatFull;
                int i = P0.flags;
                if (z5) {
                    P0.flags = i | 32768;
                } else {
                    P0.flags = i | 67108864;
                }
            }
            hfd hfdVar = new hfd();
            hfdVar.peer = wp7.p1(nl5Var.R2);
            hfdVar.join_as = inputPeer;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(hfdVar, new bj2((byte) 0));
            nl5Var.A1();
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        pk5 pk5Var = this.a;
        nl5 nl5Var = pk5Var.b;
        vg2 vg2Var = nl5Var.S2;
        k5 k5Var = nl5Var.m1;
        if (vg2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull P0 = wp7.w1(i2).P0(nl5Var.V0());
            if (P0 != null) {
                P0.flags &= -2097153;
                P0.call = null;
                q28.f(i3).k(q28.x2, Long.valueOf(nl5Var.V0()), Long.valueOf(nl5Var.S2.b.id), Boolean.FALSE);
            }
            med medVar = new med();
            vg2 vg2Var2 = nl5Var.S2;
            medVar.call = vg2Var2.h(vg2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(medVar, new jk5(pk5Var, (byte) 0));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        nl5Var.dismiss();
        q28.e().k(q28.w2, new Object[0]);
    }
}
