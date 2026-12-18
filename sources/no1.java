// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no1 implements oj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ug7 d;

    public /* synthetic */ no1(zw1 zw1Var, boolean z, ug7 ug7Var, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = z;
        this.d = ug7Var;
    }

    @Override // oj9
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        byte b2 = 0;
        ug7 ug7Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final zw1 zw1Var = this.b;
                zw1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != zw1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(ug7Var);
                    TLObject b22 = zw1Var.getMessagesController().b2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(b22);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    tL_channels_getParticipant.channel = ep7.i1(zw1Var.e);
                    tL_channels_getParticipant.participant = ep7.k1(b22);
                    final byte b3 = 0;
                    zw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new tc(b2), new rvc() { // from class: nq1
                        @Override // rvc
                        public final void a(Object obj, Object obj2) {
                            switch (b3) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    zw1 zw1Var2 = zw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        zw1Var2.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                                        zw1Var2.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        zw1Var2.getClass();
                                    }
                                    new wj3(zw1Var2, zw1Var2.e, arrayList, arrayList2, channelParticipantArr2, zw1Var2.g7, (int) zw1Var2.c(), zw1Var2.j4, true, new vc((byte) 10)).show();
                                    break;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    zw1 zw1Var3 = zw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        zw1Var3.getMessagesController().k4(tL_channels_channelParticipant2.users, false);
                                        zw1Var3.getMessagesController().d4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    new wj3(zw1Var3, zw1Var3.e, arrayList, arrayList2, channelParticipantArr3, zw1Var3.g7, (int) zw1Var3.c(), zw1Var3.j4, true, new vc((byte) 10)).show();
                                    break;
                            }
                        }
                    });
                    zw1Var.S5(true);
                    break;
                }
                break;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final zw1 zw1Var2 = this.b;
                    if (j != zw1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(ug7Var);
                        TLObject b23 = zw1Var2.getMessagesController().b2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(b23);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                        tL_channels_getParticipant2.channel = ep7.i1(zw1Var2.e);
                        tL_channels_getParticipant2.participant = ep7.k1(b23);
                        final byte b4 = 1;
                        zw1Var2.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant2, new tc(b2), new rvc() { // from class: nq1
                            @Override // rvc
                            public final void a(Object obj, Object obj2) {
                                switch (b4) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        zw1 zw1Var22 = zw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            zw1Var22.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                                            zw1Var22.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            zw1Var22.getClass();
                                        }
                                        new wj3(zw1Var22, zw1Var22.e, arrayList3, arrayList4, channelParticipantArr22, zw1Var22.g7, (int) zw1Var22.c(), zw1Var22.j4, true, new vc((byte) 10)).show();
                                        break;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        zw1 zw1Var3 = zw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            zw1Var3.getMessagesController().k4(tL_channels_channelParticipant2.users, false);
                                            zw1Var3.getMessagesController().d4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        new wj3(zw1Var3, zw1Var3.e, arrayList3, arrayList4, channelParticipantArr3, zw1Var3.g7, (int) zw1Var3.c(), zw1Var3.j4, true, new vc((byte) 10)).show();
                                        break;
                                }
                            }
                        });
                        zw1Var2.S5(true);
                        break;
                    }
                }
                break;
        }
    }
}
