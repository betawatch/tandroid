// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn1 implements oa9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ k97 d;

    public /* synthetic */ rn1(gw1 gw1Var, boolean z, k97 k97Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = z;
        this.d = k97Var;
    }

    @Override // oa9
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        byte b2 = 0;
        k97 k97Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final gw1 gw1Var = this.b;
                gw1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != gw1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(k97Var);
                    TLObject b22 = gw1Var.getMessagesController().b2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(b22);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    tL_channels_getParticipant.channel = qh7.i1(gw1Var.e);
                    tL_channels_getParticipant.participant = qh7.k1(b22);
                    final byte b3 = 0;
                    gw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new sc(b2), new fkc() { // from class: kp1
                        @Override // fkc
                        public final void a(Object obj, Object obj2) {
                            switch (b3) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    gw1 gw1Var2 = gw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        gw1Var2.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                                        gw1Var2.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        gw1Var2.getClass();
                                    }
                                    new rg3(gw1Var2, gw1Var2.e, arrayList, arrayList2, channelParticipantArr2, gw1Var2.d7, (int) gw1Var2.c(), gw1Var2.g4, true, new uc((byte) 10)).show();
                                    break;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    gw1 gw1Var3 = gw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        gw1Var3.getMessagesController().k4(tL_channels_channelParticipant2.users, false);
                                        gw1Var3.getMessagesController().d4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    new rg3(gw1Var3, gw1Var3.e, arrayList, arrayList2, channelParticipantArr3, gw1Var3.d7, (int) gw1Var3.c(), gw1Var3.g4, true, new uc((byte) 10)).show();
                                    break;
                            }
                        }
                    });
                    gw1Var.M5(true);
                    break;
                }
                break;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final gw1 gw1Var2 = this.b;
                    if (j != gw1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(k97Var);
                        TLObject b23 = gw1Var2.getMessagesController().b2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(b23);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                        tL_channels_getParticipant2.channel = qh7.i1(gw1Var2.e);
                        tL_channels_getParticipant2.participant = qh7.k1(b23);
                        final byte b4 = 1;
                        gw1Var2.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant2, new sc(b2), new fkc() { // from class: kp1
                            @Override // fkc
                            public final void a(Object obj, Object obj2) {
                                switch (b4) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        gw1 gw1Var22 = gw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            gw1Var22.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                                            gw1Var22.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            gw1Var22.getClass();
                                        }
                                        new rg3(gw1Var22, gw1Var22.e, arrayList3, arrayList4, channelParticipantArr22, gw1Var22.d7, (int) gw1Var22.c(), gw1Var22.g4, true, new uc((byte) 10)).show();
                                        break;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        gw1 gw1Var3 = gw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            gw1Var3.getMessagesController().k4(tL_channels_channelParticipant2.users, false);
                                            gw1Var3.getMessagesController().d4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        new rg3(gw1Var3, gw1Var3.e, arrayList3, arrayList4, channelParticipantArr3, gw1Var3.d7, (int) gw1Var3.c(), gw1Var3.g4, true, new uc((byte) 10)).show();
                                        break;
                                }
                            }
                        });
                        gw1Var2.M5(true);
                        break;
                    }
                }
                break;
        }
    }
}
