// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fk1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        byte b = this.a;
        int i = 0;
        boolean z = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                am.f3(new ig7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 6));
                break;
            case 1:
                am.f3(new eh(obj2, this.b, (Object) tLObject, obj, (byte) 12));
                break;
            case 2:
                am.f3(new ig7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 8));
                break;
            case 3:
                am.f3(new eh(obj2, (Object) tLObject, obj, this.b, (byte) 16));
                break;
            case 4:
                am.f3(new eh(obj2, (Object) tLObject, obj, this.b, (byte) 20));
                break;
            case 5:
                zp6 zp6Var = (zp6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                am.f3(new op6(zp6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                tL_chatInviteExported = null;
                am.f3(new op6(zp6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
            case 6:
                am.f3(new eh((rx6) obj2, tL_error, tLObject, (String) obj, this.b));
                break;
            case 7:
                am.f3(new eh(obj2, (Object) tLObject, obj, this.b, (byte) 26));
                break;
            case 8:
                li7 li7Var = (li7) obj2;
                li7Var.getClass();
                am.f3(new eh((Object) li7Var, (Object) tLObject, this.b, obj, (byte) 28));
                break;
            case 9:
                am.f3(new jx6(obj2, z, obj, (byte) 1));
                break;
            case 10:
                am.f3(new nh7(obj2, obj, (Object) tLObject, this.b, (byte) 0));
                break;
            case 11:
                am.f3(new nh7(obj2, obj, (Object) tLObject, this.b, (byte) 2));
                break;
            case 12:
                bt7 bt7Var = (bt7) obj2;
                bt7Var.getClass();
                am.f3(new nh7((Object) bt7Var, tLObject, obj, this.b, (byte) 4));
                break;
            case 13:
                am.f3(new ig7(obj2, (Object) tL_error, this.b, (Object) tLObject, obj, (byte) 16));
                break;
            case 14:
                g3a g3aVar = (g3a) obj2;
                String str = (String) obj;
                vn6 vn6Var = g3aVar.h;
                ArrayList arrayList = g3aVar.g;
                int i2 = g3aVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    g3aVar.n = str.toLowerCase();
                    li7.s1(i2).k4(tL_channels_channelParticipants.users, false);
                    li7.s1(i2).d4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    vn6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = djc.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long C1 = ca7.C1(channelParticipant.peer);
                        if (z || C1 != e) {
                            vn6Var.k(C1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            default:
                am.f3(new nh7((pcb) obj2, tLObject, z, (ce) obj));
                break;
        }
    }

    public /* synthetic */ fk1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
