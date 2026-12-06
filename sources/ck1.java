// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ck1(Object obj, Object obj2, boolean z, byte b) {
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
                ul.e3(new pf7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 6));
                break;
            case 1:
                ul.e3(new zg(obj2, this.b, (Object) tLObject, obj, (byte) 12));
                break;
            case 2:
                ul.e3(new pf7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 8));
                break;
            case 3:
                ul.e3(new zg(obj2, (Object) tLObject, obj, this.b, (byte) 16));
                break;
            case 4:
                ul.e3(new zg(obj2, (Object) tLObject, obj, this.b, (byte) 20));
                break;
            case 5:
                to6 to6Var = (to6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                ul.e3(new io6(to6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                tL_chatInviteExported = null;
                ul.e3(new io6(to6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
            case 6:
                ul.e3(new zg((yw6) obj2, tL_error, tLObject, (String) obj, this.b));
                break;
            case 7:
                ul.e3(new zg(obj2, (Object) tLObject, obj, this.b, (byte) 27));
                break;
            case 8:
                qh7 qh7Var = (qh7) obj2;
                qh7Var.getClass();
                ul.e3(new zg((Object) qh7Var, (Object) tLObject, this.b, obj, (byte) 29));
                break;
            case 9:
                ul.e3(new jw6(obj2, z, obj, (byte) 2));
                break;
            case 10:
                ul.e3(new hg7(obj2, obj, (Object) tLObject, this.b, (byte) 1));
                break;
            case 11:
                ul.e3(new hg7(obj2, obj, (Object) tLObject, this.b, (byte) 3));
                break;
            case 12:
                hs7 hs7Var = (hs7) obj2;
                hs7Var.getClass();
                ul.e3(new hg7((Object) hs7Var, (Object) tLObject, obj, this.b, (byte) 5));
                break;
            case 13:
                ul.e3(new pf7(obj2, (Object) tL_error, this.b, (Object) tLObject, obj, (byte) 16));
                break;
            case 14:
                u2a u2aVar = (u2a) obj2;
                String str = (String) obj;
                qm6 qm6Var = u2aVar.h;
                ArrayList arrayList = u2aVar.g;
                int i2 = u2aVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    u2aVar.n = str.toLowerCase();
                    qh7.s1(i2).k4(tL_channels_channelParticipants.users, false);
                    qh7.s1(i2).d4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    qm6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = uic.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long C1 = k97.C1(channelParticipant.peer);
                        if (z || C1 != e) {
                            qm6Var.k(C1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            default:
                ul.e3(new hg7(obj2, (Object) tLObject, this.b, obj, (byte) 17));
                break;
        }
    }

    public /* synthetic */ ck1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
