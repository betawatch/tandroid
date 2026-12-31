// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class en1 implements j89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ z77 d;

    public /* synthetic */ en1(wu1 wu1Var, boolean z, z77 z77Var, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = z;
        this.d = z77Var;
    }

    @Override // j89
    public final void c(long j, rgc rgcVar) {
        byte b = this.a;
        byte b2 = 0;
        z77 z77Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final wu1 wu1Var = this.b;
                wu1Var.getClass();
                if (rgcVar != null && rgcVar.reaction != null && j != wu1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(z77Var);
                    TLObject f2 = wu1Var.getMessagesController().f2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(f2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    v2e v2eVar = new v2e();
                    v2eVar.channel = gg7.k1(wu1Var.e);
                    v2eVar.participant = gg7.r1(f2);
                    final byte b3 = 0;
                    wu1Var.getConnectionsManager().sendRequestTyped(v2eVar, new mc(b2), new rjf() { // from class: xo1
                        @Override // rjf
                        public final void a(Object obj, Object obj2) {
                            switch (b3) {
                                case 0:
                                    ghd ghdVar = (ghd) obj;
                                    wu1 wu1Var2 = wu1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (ghdVar != null) {
                                        wu1Var2.getMessagesController().o4(ghdVar.users, false);
                                        wu1Var2.getMessagesController().h4(ghdVar.chats, false);
                                        channelParticipantArr2[0] = ghdVar.participant;
                                    } else {
                                        wu1Var2.getClass();
                                    }
                                    new gg3(wu1Var2, wu1Var2.e, arrayList, arrayList2, channelParticipantArr2, wu1Var2.i7, (int) wu1Var2.b(), wu1Var2.k4, true, new ud((byte) 10)).show();
                                    break;
                                default:
                                    ghd ghdVar2 = (ghd) obj;
                                    wu1 wu1Var3 = wu1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (ghdVar2 != null) {
                                        wu1Var3.getMessagesController().o4(ghdVar2.users, false);
                                        wu1Var3.getMessagesController().h4(ghdVar2.chats, false);
                                        channelParticipantArr3[0] = ghdVar2.participant;
                                    }
                                    new gg3(wu1Var3, wu1Var3.e, arrayList, arrayList2, channelParticipantArr3, wu1Var3.i7, (int) wu1Var3.b(), wu1Var3.k4, true, new ud((byte) 10)).show();
                                    break;
                            }
                        }
                    });
                    wu1Var.T5(true);
                    break;
                }
                break;
            default:
                if (rgcVar != null && rgcVar.reaction != null) {
                    final wu1 wu1Var2 = this.b;
                    if (j != wu1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(z77Var);
                        TLObject f22 = wu1Var2.getMessagesController().f2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(f22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        v2e v2eVar2 = new v2e();
                        v2eVar2.channel = gg7.k1(wu1Var2.e);
                        v2eVar2.participant = gg7.r1(f22);
                        final byte b4 = 1;
                        wu1Var2.getConnectionsManager().sendRequestTyped(v2eVar2, new mc(b2), new rjf() { // from class: xo1
                            @Override // rjf
                            public final void a(Object obj, Object obj2) {
                                switch (b4) {
                                    case 0:
                                        ghd ghdVar = (ghd) obj;
                                        wu1 wu1Var22 = wu1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (ghdVar != null) {
                                            wu1Var22.getMessagesController().o4(ghdVar.users, false);
                                            wu1Var22.getMessagesController().h4(ghdVar.chats, false);
                                            channelParticipantArr22[0] = ghdVar.participant;
                                        } else {
                                            wu1Var22.getClass();
                                        }
                                        new gg3(wu1Var22, wu1Var22.e, arrayList3, arrayList4, channelParticipantArr22, wu1Var22.i7, (int) wu1Var22.b(), wu1Var22.k4, true, new ud((byte) 10)).show();
                                        break;
                                    default:
                                        ghd ghdVar2 = (ghd) obj;
                                        wu1 wu1Var3 = wu1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (ghdVar2 != null) {
                                            wu1Var3.getMessagesController().o4(ghdVar2.users, false);
                                            wu1Var3.getMessagesController().h4(ghdVar2.chats, false);
                                            channelParticipantArr3[0] = ghdVar2.participant;
                                        }
                                        new gg3(wu1Var3, wu1Var3.e, arrayList3, arrayList4, channelParticipantArr3, wu1Var3.i7, (int) wu1Var3.b(), wu1Var3.k4, true, new ud((byte) 10)).show();
                                        break;
                                }
                            }
                        });
                        wu1Var2.T5(true);
                        break;
                    }
                }
                break;
        }
    }
}
