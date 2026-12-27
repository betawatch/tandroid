// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep1 implements dk9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ hh7 d;

    public /* synthetic */ ep1(qx1 qx1Var, boolean z, hh7 hh7Var, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = z;
        this.d = hh7Var;
    }

    @Override // dk9
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        byte b2 = 0;
        hh7 hh7Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final qx1 qx1Var = this.b;
                qx1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != qx1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(hh7Var);
                    TLObject f2 = qx1Var.getMessagesController().f2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(f2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    nxc nxcVar = new nxc();
                    nxcVar.channel = wp7.k1(qx1Var.e);
                    nxcVar.participant = wp7.o1(f2);
                    final byte b3 = 0;
                    qx1Var.getConnectionsManager().sendRequestTyped(nxcVar, new oc(b2), new xfe() { // from class: dr1
                        @Override // xfe
                        public final void a(Object obj, Object obj2) {
                            switch (b3) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    qx1 qx1Var2 = qx1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        qx1Var2.getMessagesController().q4(tL_channels_channelParticipant.users, false);
                                        qx1Var2.getMessagesController().j4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        qx1Var2.getClass();
                                    }
                                    new sk3(qx1Var2, qx1Var2.e, arrayList, arrayList2, channelParticipantArr2, qx1Var2.i7, (int) qx1Var2.c(), qx1Var2.k4, true, new wd((byte) 10)).show();
                                    break;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    qx1 qx1Var3 = qx1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        qx1Var3.getMessagesController().q4(tL_channels_channelParticipant2.users, false);
                                        qx1Var3.getMessagesController().j4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    new sk3(qx1Var3, qx1Var3.e, arrayList, arrayList2, channelParticipantArr3, qx1Var3.i7, (int) qx1Var3.c(), qx1Var3.k4, true, new wd((byte) 10)).show();
                                    break;
                            }
                        }
                    });
                    qx1Var.T5(true);
                    break;
                }
                break;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final qx1 qx1Var2 = this.b;
                    if (j != qx1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(hh7Var);
                        TLObject f22 = qx1Var2.getMessagesController().f2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(f22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        nxc nxcVar2 = new nxc();
                        nxcVar2.channel = wp7.k1(qx1Var2.e);
                        nxcVar2.participant = wp7.o1(f22);
                        final byte b4 = 1;
                        qx1Var2.getConnectionsManager().sendRequestTyped(nxcVar2, new oc(b2), new xfe() { // from class: dr1
                            @Override // xfe
                            public final void a(Object obj, Object obj2) {
                                switch (b4) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        qx1 qx1Var22 = qx1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            qx1Var22.getMessagesController().q4(tL_channels_channelParticipant.users, false);
                                            qx1Var22.getMessagesController().j4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            qx1Var22.getClass();
                                        }
                                        new sk3(qx1Var22, qx1Var22.e, arrayList3, arrayList4, channelParticipantArr22, qx1Var22.i7, (int) qx1Var22.c(), qx1Var22.k4, true, new wd((byte) 10)).show();
                                        break;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        qx1 qx1Var3 = qx1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            qx1Var3.getMessagesController().q4(tL_channels_channelParticipant2.users, false);
                                            qx1Var3.getMessagesController().j4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        new sk3(qx1Var3, qx1Var3.e, arrayList3, arrayList4, channelParticipantArr3, qx1Var3.i7, (int) qx1Var3.c(), qx1Var3.k4, true, new wd((byte) 10)).show();
                                        break;
                                }
                            }
                        });
                        qx1Var2.T5(true);
                        break;
                    }
                }
                break;
        }
    }
}
