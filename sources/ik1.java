// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ik1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ik1(Object obj, Object obj2, boolean z, byte b) {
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
                bm.f3(new ih7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 6));
                break;
            case 1:
                bm.f3(new fh(obj2, this.b, (Object) tLObject, obj, (byte) 12));
                break;
            case 2:
                bm.f3(new ih7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 8));
                break;
            case 3:
                bm.f3(new fh(obj2, (Object) tLObject, obj, this.b, (byte) 16));
                break;
            case 4:
                bm.f3(new fh(obj2, (Object) tLObject, obj, this.b, (byte) 20));
                break;
            case 5:
                vq6 vq6Var = (vq6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                bm.f3(new kq6(vq6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                tL_chatInviteExported = null;
                bm.f3(new kq6(vq6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
            case 6:
                bm.f3(new fh((py6) obj2, tL_error, tLObject, (String) obj, this.b));
                break;
            case 7:
                bm.f3(new fh(obj2, (Object) tLObject, obj, this.b, (byte) 26));
                break;
            case 8:
                lj7 lj7Var = (lj7) obj2;
                lj7Var.getClass();
                bm.f3(new fh((Object) lj7Var, (Object) tLObject, this.b, obj, (byte) 28));
                break;
            case 9:
                bm.f3(new hy6(obj2, z, obj, (byte) 1));
                break;
            case 10:
                bm.f3(new ni7(obj2, obj, (Object) tLObject, this.b, (byte) 0));
                break;
            case 11:
                bm.f3(new ni7(obj2, obj, (Object) tLObject, this.b, (byte) 2));
                break;
            case 12:
                bu7 bu7Var = (bu7) obj2;
                bu7Var.getClass();
                bm.f3(new ni7((Object) bu7Var, tLObject, obj, this.b, (byte) 4));
                break;
            case 13:
                bm.f3(new ih7(obj2, (Object) tL_error, this.b, (Object) tLObject, obj, (byte) 16));
                break;
            case 14:
                p4a p4aVar = (p4a) obj2;
                String str = (String) obj;
                to6 to6Var = p4aVar.h;
                ArrayList arrayList = p4aVar.g;
                int i2 = p4aVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    p4aVar.n = str.toLowerCase();
                    lj7.s1(i2).k4(tL_channels_channelParticipants.users, false);
                    lj7.s1(i2).d4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    to6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = dlc.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long C1 = ab7.C1(channelParticipant.peer);
                        if (z || C1 != e) {
                            to6Var.k(C1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            default:
                bm.f3(new ni7((eeb) obj2, tLObject, z, (de) obj));
                break;
        }
    }

    public /* synthetic */ ik1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
