// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm1 implements v59 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ y57 d;

    public /* synthetic */ mm1(cv1 cv1Var, boolean z, y57 y57Var, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = z;
        this.d = y57Var;
    }

    @Override // v59
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        byte b2 = 0;
        y57 y57Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final cv1 cv1Var = this.b;
                cv1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != cv1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(y57Var);
                    TLObject b22 = cv1Var.getMessagesController().b2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(b22);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    tL_channels_getParticipant.channel = ce7.i1(cv1Var.e);
                    tL_channels_getParticipant.participant = ce7.k1(b22);
                    final byte b3 = 0;
                    cv1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new hc(b2), new zec() { // from class: jo1
                        @Override // zec
                        public final void a(Object obj, Object obj2) {
                            switch (b3) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    cv1 cv1Var2 = cv1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        cv1Var2.getMessagesController().j4(tL_channels_channelParticipant.users, false);
                                        cv1Var2.getMessagesController().c4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        cv1Var2.getClass();
                                    }
                                    new ve3(cv1Var2, cv1Var2.e, arrayList, arrayList2, channelParticipantArr2, cv1Var2.d7, (int) cv1Var2.c(), cv1Var2.g4, true, new jc((byte) 10)).show();
                                    break;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    cv1 cv1Var3 = cv1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        cv1Var3.getMessagesController().j4(tL_channels_channelParticipant2.users, false);
                                        cv1Var3.getMessagesController().c4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    new ve3(cv1Var3, cv1Var3.e, arrayList, arrayList2, channelParticipantArr3, cv1Var3.d7, (int) cv1Var3.c(), cv1Var3.g4, true, new jc((byte) 10)).show();
                                    break;
                            }
                        }
                    });
                    cv1Var.L5(true);
                    break;
                }
                break;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final cv1 cv1Var2 = this.b;
                    if (j != cv1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(y57Var);
                        TLObject b23 = cv1Var2.getMessagesController().b2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(b23);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                        tL_channels_getParticipant2.channel = ce7.i1(cv1Var2.e);
                        tL_channels_getParticipant2.participant = ce7.k1(b23);
                        final byte b4 = 1;
                        cv1Var2.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant2, new hc(b2), new zec() { // from class: jo1
                            @Override // zec
                            public final void a(Object obj, Object obj2) {
                                switch (b4) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        cv1 cv1Var22 = cv1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            cv1Var22.getMessagesController().j4(tL_channels_channelParticipant.users, false);
                                            cv1Var22.getMessagesController().c4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            cv1Var22.getClass();
                                        }
                                        new ve3(cv1Var22, cv1Var22.e, arrayList3, arrayList4, channelParticipantArr22, cv1Var22.d7, (int) cv1Var22.c(), cv1Var22.g4, true, new jc((byte) 10)).show();
                                        break;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        cv1 cv1Var3 = cv1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            cv1Var3.getMessagesController().j4(tL_channels_channelParticipant2.users, false);
                                            cv1Var3.getMessagesController().c4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        new ve3(cv1Var3, cv1Var3.e, arrayList3, arrayList4, channelParticipantArr3, cv1Var3.d7, (int) cv1Var3.c(), cv1Var3.g4, true, new jc((byte) 10)).show();
                                        break;
                                }
                            }
                        });
                        cv1Var2.L5(true);
                        break;
                    }
                }
                break;
        }
    }
}
