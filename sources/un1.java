// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class un1 implements cc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ xa7 d;

    public /* synthetic */ un1(yv1 yv1Var, boolean z, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = z;
        this.d = xa7Var;
    }

    @Override // cc9
    public final void e(long j, kfc kfcVar) {
        byte b = this.a;
        byte b2 = 0;
        xa7 xa7Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final yv1 yv1Var = this.b;
                yv1Var.getClass();
                if (kfcVar != null && kfcVar.reaction != null && j != yv1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(xa7Var);
                    TLObject f2 = yv1Var.getMessagesController().f2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(f2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    yqd yqdVar = new yqd();
                    yqdVar.channel = gj7.k1(yv1Var.e);
                    yqdVar.participant = gj7.r1(f2);
                    final byte b3 = 0;
                    yv1Var.getConnectionsManager().sendRequestTyped(yqdVar, new lc(b2), new w7f() { // from class: tp1
                        @Override // w7f
                        public final void a(Object obj, Object obj2) {
                            switch (b3) {
                                case 0:
                                    k6d k6dVar = (k6d) obj;
                                    yv1 yv1Var2 = yv1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (k6dVar != null) {
                                        yv1Var2.getMessagesController().q4(k6dVar.users, false);
                                        yv1Var2.getMessagesController().j4(k6dVar.chats, false);
                                        channelParticipantArr2[0] = k6dVar.participant;
                                    } else {
                                        yv1Var2.getClass();
                                    }
                                    new xh3(yv1Var2, yv1Var2.e, arrayList, arrayList2, channelParticipantArr2, yv1Var2.i7, (int) yv1Var2.b(), yv1Var2.k4, true, new sd((byte) 10)).show();
                                    break;
                                default:
                                    k6d k6dVar2 = (k6d) obj;
                                    yv1 yv1Var3 = yv1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (k6dVar2 != null) {
                                        yv1Var3.getMessagesController().q4(k6dVar2.users, false);
                                        yv1Var3.getMessagesController().j4(k6dVar2.chats, false);
                                        channelParticipantArr3[0] = k6dVar2.participant;
                                    }
                                    new xh3(yv1Var3, yv1Var3.e, arrayList, arrayList2, channelParticipantArr3, yv1Var3.i7, (int) yv1Var3.b(), yv1Var3.k4, true, new sd((byte) 10)).show();
                                    break;
                            }
                        }
                    });
                    yv1Var.T5(true);
                    break;
                }
                break;
            default:
                if (kfcVar != null && kfcVar.reaction != null) {
                    final yv1 yv1Var2 = this.b;
                    if (j != yv1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(xa7Var);
                        TLObject f22 = yv1Var2.getMessagesController().f2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(f22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        yqd yqdVar2 = new yqd();
                        yqdVar2.channel = gj7.k1(yv1Var2.e);
                        yqdVar2.participant = gj7.r1(f22);
                        final byte b4 = 1;
                        yv1Var2.getConnectionsManager().sendRequestTyped(yqdVar2, new lc(b2), new w7f() { // from class: tp1
                            @Override // w7f
                            public final void a(Object obj, Object obj2) {
                                switch (b4) {
                                    case 0:
                                        k6d k6dVar = (k6d) obj;
                                        yv1 yv1Var22 = yv1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (k6dVar != null) {
                                            yv1Var22.getMessagesController().q4(k6dVar.users, false);
                                            yv1Var22.getMessagesController().j4(k6dVar.chats, false);
                                            channelParticipantArr22[0] = k6dVar.participant;
                                        } else {
                                            yv1Var22.getClass();
                                        }
                                        new xh3(yv1Var22, yv1Var22.e, arrayList3, arrayList4, channelParticipantArr22, yv1Var22.i7, (int) yv1Var22.b(), yv1Var22.k4, true, new sd((byte) 10)).show();
                                        break;
                                    default:
                                        k6d k6dVar2 = (k6d) obj;
                                        yv1 yv1Var3 = yv1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (k6dVar2 != null) {
                                            yv1Var3.getMessagesController().q4(k6dVar2.users, false);
                                            yv1Var3.getMessagesController().j4(k6dVar2.chats, false);
                                            channelParticipantArr3[0] = k6dVar2.participant;
                                        }
                                        new xh3(yv1Var3, yv1Var3.e, arrayList3, arrayList4, channelParticipantArr3, yv1Var3.i7, (int) yv1Var3.b(), yv1Var3.k4, true, new sd((byte) 10)).show();
                                        break;
                                }
                            }
                        });
                        yv1Var2.T5(true);
                        break;
                    }
                }
                break;
        }
    }
}
