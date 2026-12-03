// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln1 implements w89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ s87 d;

    public /* synthetic */ ln1(bw1 bw1Var, boolean z, s87 s87Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = z;
        this.d = s87Var;
    }

    @Override // w89
    public final void k(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        byte b2 = 0;
        s87 s87Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final bw1 bw1Var = this.b;
                bw1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != bw1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(s87Var);
                    TLObject b22 = bw1Var.getMessagesController().b2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(b22);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    tL_channels_getParticipant.channel = yg7.i1(bw1Var.e);
                    tL_channels_getParticipant.participant = yg7.k1(b22);
                    final byte b3 = 0;
                    bw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new pc(b2), new iic() { // from class: ip1
                        @Override // iic
                        public final void a(Object obj, Object obj2) {
                            switch (b3) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    bw1 bw1Var2 = bw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        bw1Var2.getMessagesController().i4(tL_channels_channelParticipant.users, false);
                                        bw1Var2.getMessagesController().b4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        bw1Var2.getClass();
                                    }
                                    new lg3(bw1Var2, bw1Var2.e, arrayList, arrayList2, channelParticipantArr2, bw1Var2.d7, (int) bw1Var2.c(), bw1Var2.g4, true, new rc((byte) 10)).show();
                                    break;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    bw1 bw1Var3 = bw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        bw1Var3.getMessagesController().i4(tL_channels_channelParticipant2.users, false);
                                        bw1Var3.getMessagesController().b4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    new lg3(bw1Var3, bw1Var3.e, arrayList, arrayList2, channelParticipantArr3, bw1Var3.d7, (int) bw1Var3.c(), bw1Var3.g4, true, new rc((byte) 10)).show();
                                    break;
                            }
                        }
                    });
                    bw1Var.M5(true);
                    break;
                }
                break;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final bw1 bw1Var2 = this.b;
                    if (j != bw1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(s87Var);
                        TLObject b23 = bw1Var2.getMessagesController().b2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(b23);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                        tL_channels_getParticipant2.channel = yg7.i1(bw1Var2.e);
                        tL_channels_getParticipant2.participant = yg7.k1(b23);
                        final byte b4 = 1;
                        bw1Var2.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant2, new pc(b2), new iic() { // from class: ip1
                            @Override // iic
                            public final void a(Object obj, Object obj2) {
                                switch (b4) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        bw1 bw1Var22 = bw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            bw1Var22.getMessagesController().i4(tL_channels_channelParticipant.users, false);
                                            bw1Var22.getMessagesController().b4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            bw1Var22.getClass();
                                        }
                                        new lg3(bw1Var22, bw1Var22.e, arrayList3, arrayList4, channelParticipantArr22, bw1Var22.d7, (int) bw1Var22.c(), bw1Var22.g4, true, new rc((byte) 10)).show();
                                        break;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        bw1 bw1Var3 = bw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            bw1Var3.getMessagesController().i4(tL_channels_channelParticipant2.users, false);
                                            bw1Var3.getMessagesController().b4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        new lg3(bw1Var3, bw1Var3.e, arrayList3, arrayList4, channelParticipantArr3, bw1Var3.d7, (int) bw1Var3.c(), bw1Var3.g4, true, new rc((byte) 10)).show();
                                        break;
                                }
                            }
                        });
                        bw1Var2.M5(true);
                        break;
                    }
                }
                break;
        }
    }
}
