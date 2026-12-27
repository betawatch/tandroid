// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp1 implements cl9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ vh7 d;

    public /* synthetic */ fp1(rx1 rx1Var, boolean z, vh7 vh7Var, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = z;
        this.d = vh7Var;
    }

    @Override // cl9
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        byte b2 = 0;
        vh7 vh7Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final rx1 rx1Var = this.b;
                rx1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != rx1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(vh7Var);
                    TLObject f2 = rx1Var.getMessagesController().f2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(f2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    vyc vycVar = new vyc();
                    vycVar.channel = kq7.k1(rx1Var.e);
                    vycVar.participant = kq7.o1(f2);
                    final byte b3 = 0;
                    rx1Var.getConnectionsManager().sendRequestTyped(vycVar, new oc(b2), new jhe() { // from class: er1
                        @Override // jhe
                        public final void a(Object obj, Object obj2) {
                            switch (b3) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    rx1 rx1Var2 = rx1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        rx1Var2.getMessagesController().q4(tL_channels_channelParticipant.users, false);
                                        rx1Var2.getMessagesController().j4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        rx1Var2.getClass();
                                    }
                                    new tk3(rx1Var2, rx1Var2.e, arrayList, arrayList2, channelParticipantArr2, rx1Var2.i7, (int) rx1Var2.c(), rx1Var2.k4, true, new wd((byte) 10)).show();
                                    break;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    rx1 rx1Var3 = rx1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        rx1Var3.getMessagesController().q4(tL_channels_channelParticipant2.users, false);
                                        rx1Var3.getMessagesController().j4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    new tk3(rx1Var3, rx1Var3.e, arrayList, arrayList2, channelParticipantArr3, rx1Var3.i7, (int) rx1Var3.c(), rx1Var3.k4, true, new wd((byte) 10)).show();
                                    break;
                            }
                        }
                    });
                    rx1Var.T5(true);
                    break;
                }
                break;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final rx1 rx1Var2 = this.b;
                    if (j != rx1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(vh7Var);
                        TLObject f22 = rx1Var2.getMessagesController().f2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(f22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        vyc vycVar2 = new vyc();
                        vycVar2.channel = kq7.k1(rx1Var2.e);
                        vycVar2.participant = kq7.o1(f22);
                        final byte b4 = 1;
                        rx1Var2.getConnectionsManager().sendRequestTyped(vycVar2, new oc(b2), new jhe() { // from class: er1
                            @Override // jhe
                            public final void a(Object obj, Object obj2) {
                                switch (b4) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        rx1 rx1Var22 = rx1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            rx1Var22.getMessagesController().q4(tL_channels_channelParticipant.users, false);
                                            rx1Var22.getMessagesController().j4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            rx1Var22.getClass();
                                        }
                                        new tk3(rx1Var22, rx1Var22.e, arrayList3, arrayList4, channelParticipantArr22, rx1Var22.i7, (int) rx1Var22.c(), rx1Var22.k4, true, new wd((byte) 10)).show();
                                        break;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        rx1 rx1Var3 = rx1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            rx1Var3.getMessagesController().q4(tL_channels_channelParticipant2.users, false);
                                            rx1Var3.getMessagesController().j4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        new tk3(rx1Var3, rx1Var3.e, arrayList3, arrayList4, channelParticipantArr3, rx1Var3.i7, (int) rx1Var3.c(), rx1Var3.k4, true, new wd((byte) 10)).show();
                                        break;
                                }
                            }
                        });
                        rx1Var2.T5(true);
                        break;
                    }
                }
                break;
        }
    }
}
