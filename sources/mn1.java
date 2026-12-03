// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn1 implements x89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ u87 d;

    public /* synthetic */ mn1(cw1 cw1Var, boolean z, u87 u87Var, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = z;
        this.d = u87Var;
    }

    @Override // x89
    public final void k(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        byte b2 = 0;
        u87 u87Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final cw1 cw1Var = this.b;
                cw1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != cw1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(u87Var);
                    TLObject b22 = cw1Var.getMessagesController().b2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(b22);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    tL_channels_getParticipant.channel = ah7.i1(cw1Var.e);
                    tL_channels_getParticipant.participant = ah7.k1(b22);
                    final byte b3 = 0;
                    cw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new qc(b2), new jic() { // from class: fp1
                        @Override // jic
                        public final void a(Object obj, Object obj2) {
                            switch (b3) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    cw1 cw1Var2 = cw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        cw1Var2.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                                        cw1Var2.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        cw1Var2.getClass();
                                    }
                                    new mg3(cw1Var2, cw1Var2.e, arrayList, arrayList2, channelParticipantArr2, cw1Var2.d7, (int) cw1Var2.c(), cw1Var2.g4, true, new sc((byte) 10)).show();
                                    break;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    cw1 cw1Var3 = cw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        cw1Var3.getMessagesController().k4(tL_channels_channelParticipant2.users, false);
                                        cw1Var3.getMessagesController().d4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    new mg3(cw1Var3, cw1Var3.e, arrayList, arrayList2, channelParticipantArr3, cw1Var3.d7, (int) cw1Var3.c(), cw1Var3.g4, true, new sc((byte) 10)).show();
                                    break;
                            }
                        }
                    });
                    cw1Var.M5(true);
                    break;
                }
                break;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final cw1 cw1Var2 = this.b;
                    if (j != cw1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(u87Var);
                        TLObject b23 = cw1Var2.getMessagesController().b2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(b23);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                        tL_channels_getParticipant2.channel = ah7.i1(cw1Var2.e);
                        tL_channels_getParticipant2.participant = ah7.k1(b23);
                        final byte b4 = 1;
                        cw1Var2.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant2, new qc(b2), new jic() { // from class: fp1
                            @Override // jic
                            public final void a(Object obj, Object obj2) {
                                switch (b4) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        cw1 cw1Var22 = cw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            cw1Var22.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                                            cw1Var22.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            cw1Var22.getClass();
                                        }
                                        new mg3(cw1Var22, cw1Var22.e, arrayList3, arrayList4, channelParticipantArr22, cw1Var22.d7, (int) cw1Var22.c(), cw1Var22.g4, true, new sc((byte) 10)).show();
                                        break;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        cw1 cw1Var3 = cw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            cw1Var3.getMessagesController().k4(tL_channels_channelParticipant2.users, false);
                                            cw1Var3.getMessagesController().d4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        new mg3(cw1Var3, cw1Var3.e, arrayList3, arrayList4, channelParticipantArr3, cw1Var3.d7, (int) cw1Var3.c(), cw1Var3.g4, true, new sc((byte) 10)).show();
                                        break;
                                }
                            }
                        });
                        cw1Var2.M5(true);
                        break;
                    }
                }
                break;
        }
    }
}
